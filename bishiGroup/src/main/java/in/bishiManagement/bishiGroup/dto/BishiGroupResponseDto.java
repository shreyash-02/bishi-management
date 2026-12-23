package in.bishiManagement.bishiGroup.dto;

import in.bishiManagement.bishiGroup.enums.BishiType;
import in.bishiManagement.bishiGroup.enums.GroupStatus;
import in.bishiManagement.bishiGroup.enums.InterestPaymentMode;
import in.bishiManagement.bishiGroup.enums.WinnerSelectionMode;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BishiGroupResponseDto {

        private Long id;
        private String groupName;
        private BishiType bishiType;
        private Integer totalMembers;
        private BigDecimal monthlyAmount;
        private BigDecimal interestRate;
        private BigDecimal interestPool;
        private BigDecimal monthlyCollection;   // totalMembers x monthlyAmount
//        private Long organizerId;
//        private BigDecimal organizerCommissionRate;
        private BigDecimal winnerAmount;
        private WinnerSelectionMode winnerSelection;
        private InterestPaymentMode interestPaymentMode;
        private LocalDate startDate;
        private LocalDate endDate;
        private Integer totalDuration;
        private String description;
        private GroupStatus status;
        private LocalDateTime createdAt;
    }

