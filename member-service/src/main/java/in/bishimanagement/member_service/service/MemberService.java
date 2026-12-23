package in.bishimanagement.member_service.service;

import in.bishimanagement.member_service.client.GroupServiceClient;
import in.bishimanagement.member_service.dto.*;
import in.bishimanagement.member_service.entity.BishiMember;
import in.bishimanagement.member_service.entity.Member;
import in.bishimanagement.member_service.enums.MemberStatus;
import in.bishimanagement.member_service.exception.BadRequestException;
import in.bishimanagement.member_service.exception.ResourceNotFoundException;
import in.bishimanagement.member_service.mapper.MemberMapper;
import in.bishimanagement.member_service.repository.BishiMemberRepository;
import in.bishimanagement.member_service.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final BishiMemberRepository bishiMemberRepository;
    private final GroupServiceClient groupClient;
    private final MemberMapper mapper;

    @Value("${app.member.early-join-days:7}")
    private int earlyJoinDays;

    // create
    @Transactional
    public MemberResponseDto create(MemberRequestDto req) {

        // 1. validate the group with the group service
        GroupInfo group = groupClient.getGroup(req.getGroupId());
        if (!"ACTIVE".equals(group.getStatus())) {
            throw new BadRequestException("Members can only be added to an ACTIVE group");
        }
//        if (req.getJoinMonth() > group.getTotalDuration()) {
//            throw new BadRequestException("Join month cannot be more than " + group.getTotalDuration());
//        }

        //member joining date must be under 1st month of group start date
        LocalDate joiningDate = req.getJoiningDate();
        LocalDate windowStart = group.getStartDate().minusDays(earlyJoinDays);
        LocalDate windowEnd = group.getStartDate().plusMonths(1).minusDays(1);

        if (joiningDate.isBefore(windowStart) || joiningDate.isAfter(windowEnd)) {
            throw new BadRequestException("Joining date must be between " + windowStart + " and " + windowEnd);
        }

        // 2. one add at a time per group (released when the transaction ends)
        bishiMemberRepository.lockGroup(req.getGroupId());

        // 3. capacity check uses the group's own totalMembers
        long current = bishiMemberRepository.countByGroupId(req.getGroupId());
        if (current >= group.getTotalMembers()) {
            throw new BadRequestException("Group is full (" + group.getTotalMembers() + " members)");
        }

        // 4. reuse the person if the mobile already exists, otherwise create
        Member member = memberRepository.findByMobileAndDeletedFalse(req.getMobile())
                .orElseGet(() -> memberRepository.save(mapper.toMember(req)));

        if (member.getStatus() != MemberStatus.ACTIVE) {
            throw new BadRequestException("This member is INACTIVE");
        }
        if (bishiMemberRepository.existsByGroupIdAndMemberId(req.getGroupId(), member.getId())) {
            throw new BadRequestException("Member is already in this group");
        }

        // 5. link to the group with the next member number
        int nextNumber = bishiMemberRepository.findMaxMemberNumber(req.getGroupId()) + 1;

        BishiMember link = BishiMember.builder()
                .groupId(req.getGroupId())
                .member(member)
                .memberNumber(nextNumber)
                .joinMonth(req.getJoinMonth())
                .joiningDate(req.getJoiningDate())
                .initialPayment(group.getMonthlyAmount())
                .build();

        return mapper.toResponse(bishiMemberRepository.save(link));
    }

    // get all
    @Transactional(readOnly = true)
    public PageResponse<MemberResponseDto> getAll(Long groupId, String name, Pageable pageable) {
        String searchName = (name == null) ? "" : name.trim();
        return PageResponse.from(
                bishiMemberRepository.search(groupId, searchName, pageable).map(mapper::toResponse));
    }

    // get by id
    @Transactional(readOnly = true)
    public MemberDetailResponse getById(Long id) {
        Member member = findMemberOrThrow(id);
        return mapper.toDetail(member, bishiMemberRepository.findByMemberId(id));
    }

    // update personal details
    @Transactional
    public MemberDetailResponse update(Long id, MemberUpdateRequest req) {
        Member member = findMemberOrThrow(id);
        if (memberRepository.existsByMobileAndIdNotAndDeletedFalse(req.getMobile(), id)) {
            throw new BadRequestException("Mobile number is already used by another member");
        }
        member.setFullName(req.getFullName());
        member.setMobile(req.getMobile());
        member.setEmail(req.getEmail());
        member.setDateOfBirth(req.getDateOfBirth());
        member.setGender(req.getGender());
        member.setAddress(req.getAddress());
        member.setCity(req.getCity());
        member.setState(req.getState());
        member.setPincode(req.getPincode());
        member.setLoginAccess(req.isLoginAccess());
        memberRepository.save(member);
        return mapper.toDetail(member, bishiMemberRepository.findByMemberId(id));
    }

    // update status
    @Transactional
    public MemberDetailResponse updateStatus(Long id, MemberStatus status) {
        Member member = findMemberOrThrow(id);
        member.setStatus(status);
        memberRepository.save(member);
        return mapper.toDetail(member, bishiMemberRepository.findByMemberId(id));
    }

    private Member findMemberOrThrow(Long id) {
        return memberRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
    }
}