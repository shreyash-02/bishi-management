package in.bishiManagement.bishiGroup.Service;

import in.bishiManagement.bishiGroup.dto.BishiGroupRequestDto;
import in.bishiManagement.bishiGroup.dto.BishiGroupResponseDto;
import in.bishiManagement.bishiGroup.dto.PageResponse;
import in.bishiManagement.bishiGroup.entity.BishiGroup;
import in.bishiManagement.bishiGroup.enums.GroupStatus;
import in.bishiManagement.bishiGroup.exception.BadRequestException;
import in.bishiManagement.bishiGroup.exception.ResourceNotFoundException;
import in.bishiManagement.bishiGroup.mapper.BishiGroupMapper;
import in.bishiManagement.bishiGroup.repository.BishiGroupRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.PublicKey;
import java.util.List;

@Service
public class BishiGroupService {

    BishiGroupRepository bishiGroupRepository;
    BishiGroupMapper bishiGroupMapper;

    public BishiGroupService(BishiGroupRepository bishiGroupRepository, BishiGroupMapper bishiGroupMapper)
    {
        this.bishiGroupRepository = bishiGroupRepository;
        this.bishiGroupMapper = bishiGroupMapper;
    }

    //save
    @Transactional
    public BishiGroupResponseDto createBishiGroup(BishiGroupRequestDto request)
    {
        BishiGroup group = bishiGroupMapper.toEntity(request);
        applyCalculation(group);
        group.setStatus(GroupStatus.ACTIVE);

        return bishiGroupMapper.toResponse(bishiGroupRepository.save(group));
    }

    //getAll
    @Transactional(readOnly=true)
    public PageResponse<BishiGroupResponseDto> getAllBishiGroups(GroupStatus status, String name, Pageable pageable) {
        String searchName = (name == null) ? "" : name.trim();

        Page<BishiGroupResponseDto> result = bishiGroupRepository.search(status,searchName,pageable)
                                                                 .map(bishiGroupMapper::toResponse);
        return PageResponse.from(result);

    }

    //getById
    @Transactional(readOnly = true)
    public BishiGroupResponseDto getBishiById(Long id){
        BishiGroup group = bishiGroupRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Bishi group",id));

        return bishiGroupMapper.toResponse(group);
    }

    //update
    @Transactional
    public BishiGroupResponseDto updateBishiGroup(Long id, BishiGroupRequestDto request)
    {
        BishiGroup group = bishiGroupRepository.findById(id)
                        .orElseThrow(()-> new ResourceNotFoundException("bishi group", id));

        group.setGroupName(request.getGroupName());
        group.setBishiType(request.getBishiType());
        group.setTotalMembers(request.getTotalMembers());
        group.setMonthlyAmount(request.getMonthlyAmount());
        group.setInterestRate(request.getInterestRate());
//        group.setOrganizerId(request.getOrganizerId());
        group.setWinnerSelection(request.getWinnerSelection());
        group.setInterestPaymentMode(request.getInterestPaymentMode());
        group.setStartDate(request.getStartDate());
        group.setDescription(request.getDescription());

        applyCalculation(group); //recalculates endDate, pool, winner amount

        return bishiGroupMapper.toResponse(bishiGroupRepository.save(group));

    }

    //delete
    @Transactional
    public void deleteBishiGroup(Long id){

        BishiGroup group = bishiGroupRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Bishi group",id));

        bishiGroupRepository.delete(group);
    }

    //patch to update only status
    @Transactional
    public BishiGroupResponseDto updateStatus(Long id, GroupStatus newStatus)
    {
        BishiGroup group = bishiGroupRepository.findById(id)
                          .orElseThrow(()->new ResourceNotFoundException("Bishi group",id));

        if(group.getStatus()==GroupStatus.COMPLETED){
            throw new BadRequestException("a complete group cannot be changed");
        }

        if(newStatus == GroupStatus.COMPLETED){
            throw new BadRequestException("Status completed is set by system when the group closed");
        }

        group.setStatus(newStatus);
        return bishiGroupMapper.toResponse(bishiGroupRepository.save(group));
    }

    //helper method used by both create and update method
    private void applyCalculation(BishiGroup group)
    {
        int duration = group.getTotalMembers();

        BigDecimal totalCollection = group.getMonthlyAmount().multiply(BigDecimal.valueOf(group.getTotalMembers()));

        BigDecimal interestPool = totalCollection.multiply(group.getInterestRate()).divide(BigDecimal.valueOf(100),2,RoundingMode.HALF_UP);

        group.setTotalDuration(duration);
        group.setEndDate(group.getStartDate().plusMonths(duration).minusDays(1));
        group.setInterestPool(interestPool);
        group.setWinnerAmount(totalCollection.subtract(interestPool));
    }

}
