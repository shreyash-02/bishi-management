package in.bishimanagement.member_service.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
public class MembershipDto {

    private Long bishiMemberId;
    private Long groupId;
    private Integer memberNumber;
    private Integer joinMonth;
    private LocalDate joiningDate;
    private BigDecimal initialPayment;
}
