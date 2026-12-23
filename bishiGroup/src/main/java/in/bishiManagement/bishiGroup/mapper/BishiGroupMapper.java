package in.bishiManagement.bishiGroup.mapper;

import in.bishiManagement.bishiGroup.dto.BishiGroupRequestDto;
import in.bishiManagement.bishiGroup.dto.BishiGroupResponseDto;
import in.bishiManagement.bishiGroup.entity.BishiGroup;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BishiGroupMapper {

    public BishiGroup toEntity(BishiGroupRequestDto request)
    {
        BishiGroup group = new BishiGroup();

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

        return group;
    }

    public BishiGroupResponseDto toResponse(BishiGroup group)
    {
         BishiGroupResponseDto response = new BishiGroupResponseDto();

        response.setId(group.getId());
        response.setGroupName(group.getGroupName());
        response.setBishiType(group.getBishiType());
        response.setTotalMembers(group.getTotalMembers());
        response.setMonthlyAmount((group.getMonthlyAmount()));
        response.setInterestRate(group.getInterestRate());
        response.setInterestPool(group.getInterestPool());
        response.setWinnerAmount(group.getWinnerAmount());
        response.setMonthlyCollection(group.getMonthlyAmount().multiply(BigDecimal.valueOf(group.getTotalMembers())));
//        response.setOrganizerId(group.getOrganizerId());
//        response.setOrganizerCommissionRate(group.getOrganizerCommissionRate());
        response.setWinnerSelection(group.getWinnerSelection());

        response.setInterestPaymentMode(group.getInterestPaymentMode());
        response.setStartDate(group.getStartDate());
        response.setEndDate(group.getEndDate());
        response.setTotalDuration(group.getTotalDuration());
        response.setDescription(group.getDescription());
        response.setStatus(group.getStatus());
        response.setCreatedAt(group.getCreatedAt());

        return response;

    }
}
