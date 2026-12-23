package in.bishimanagement.member_service.mapper;

import in.bishimanagement.member_service.dto.MemberDetailResponse;
import in.bishimanagement.member_service.dto.MemberRequestDto;
import in.bishimanagement.member_service.dto.MemberResponseDto;
import in.bishimanagement.member_service.dto.MembershipDto;
import in.bishimanagement.member_service.entity.BishiMember;
import in.bishimanagement.member_service.entity.Member;
import in.bishimanagement.member_service.enums.MemberStatus;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MemberMapper {

    public Member toMember(MemberRequestDto r)
    {
        return Member.builder()
                .fullName(r.getFullName())
                .mobile(r.getMobile())
                .email(r.getEmail())
                .dateOfBirth(r.getDateOfBirth())
                .gender(r.getGender())
                .address(r.getAddress())
                .city(r.getCity())
                .state(r.getState())
                .pincode(r.getPincode())
                .loginAccess(r.isLoginAccess())
                .status(MemberStatus.ACTIVE)
                .build();
    }

    // one list row = one member in one group
    public MemberResponseDto toResponse(BishiMember b) {
        Member m = b.getMember();
        return MemberResponseDto.builder()
                .memberId(m.getId())
                .bishiMemberId(b.getId())
                .groupId(b.getGroupId())
                .memberNumber(b.getMemberNumber())
                .joinMonth(b.getJoinMonth())
                .joiningDate(b.getJoiningDate())
                .initialPayment(b.getInitialPayment())
                .fullName(m.getFullName())
                .mobile(m.getMobile())
                .email(m.getEmail())
                .dateOfBirth(m.getDateOfBirth())
                .gender(m.getGender())
                .address(m.getAddress())
                .city(m.getCity())
                .state(m.getState())
                .pincode(m.getPincode())
                .status(m.getStatus())
                .loginAccess(m.isLoginAccess())
                .createdAt(m.getCreatedAt())
                .build();
    }

    public MemberDetailResponse toDetail(Member m, List<BishiMember> memberships) {
        return MemberDetailResponse.builder()
                .memberId(m.getId())
                .fullName(m.getFullName())
                .mobile(m.getMobile())
                .email(m.getEmail())
                .dateOfBirth(m.getDateOfBirth())
                .gender(m.getGender())
                .address(m.getAddress())
                .city(m.getCity())
                .state(m.getState())
                .pincode(m.getPincode())
                .status(m.getStatus())
                .loginAccess(m.isLoginAccess())
                .createdAt(m.getCreatedAt())
                .memberships(memberships.stream().map(b -> MembershipDto.builder()
                        .bishiMemberId(b.getId())
                        .groupId(b.getGroupId())
                        .memberNumber(b.getMemberNumber())
                        .joinMonth(b.getJoinMonth())
                        .joiningDate(b.getJoiningDate())
                        .initialPayment(b.getInitialPayment())
                        .build()).toList())
                .build();
    }
}
