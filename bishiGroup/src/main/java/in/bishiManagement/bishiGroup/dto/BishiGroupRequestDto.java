package in.bishiManagement.bishiGroup.dto;

import in.bishiManagement.bishiGroup.enums.BishiType;
import in.bishiManagement.bishiGroup.enums.InterestPaymentMode;
import in.bishiManagement.bishiGroup.enums.WinnerSelectionMode;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class BishiGroupRequestDto {

    @NotBlank(message = "Group name is required")
    @Size(max = 150)
    private String groupName;

    @NotNull(message = "Bishi type is required")
    private BishiType bishiType;

    @NotNull(message = "Total members is required")
    @Min(value = 2, message = "Minimum 2 members")
    private Integer totalMembers;

    @NotNull(message = "Monthly amount is required")
    @Positive(message = "Monthly amount must be greater than 0")
    private BigDecimal monthlyAmount;

    @NotNull(message = "Interest rate is required")
    @PositiveOrZero
    private BigDecimal interestRate;

//    @Positive(message = "Organizer ID must be positive")
//    private Long organizerId;

    @NotNull(message = "Winner selection is required")
    private WinnerSelectionMode winnerSelection;

    @NotNull(message = "Interest payment mode is required")
    private InterestPaymentMode interestPaymentMode;

    @NotNull(message = "Start date is required")
    private LocalDate startDate;

    @Size(max = 500)
    private String description;
}
