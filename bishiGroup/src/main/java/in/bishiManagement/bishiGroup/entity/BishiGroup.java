package in.bishiManagement.bishiGroup.entity;

import in.bishiManagement.bishiGroup.enums.BishiType;
import in.bishiManagement.bishiGroup.enums.GroupStatus;
import in.bishiManagement.bishiGroup.enums.InterestPaymentMode;
import in.bishiManagement.bishiGroup.enums.WinnerSelectionMode;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Table(name ="bishi_groups")
@Getter
@Setter
@NoArgsConstructor
@Entity
@Builder
@AllArgsConstructor
@SQLDelete(sql = "UPDATE bishi_groups SET deleted = true, deleted_at = now() WHERE id = ?")
@SQLRestriction("deleted = false")
public class BishiGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_name", nullable = false, length = 150)
    private String groupName;

    @Enumerated(EnumType.STRING)
    @Column(name = "bishi_type", nullable = false, length = 30)
    private BishiType bishiType;

    @Column(name = "total_members", nullable = false)
    private Integer totalMembers;

    @Column(name = "monthly_amount", nullable = false, precision = 14, scale = 2)
    private BigDecimal monthlyAmount;

    @Column(name = "interest_rate", nullable = false, precision = 5, scale = 2)
    private BigDecimal interestRate;

    @Column(name = "interest_pool", precision = 14, scale = 2)
    private BigDecimal interestPool;

    @Column(name = "winner_amount", precision = 14, scale = 2)
    private BigDecimal winnerAmount;

//    @Column(name = "organizer_id")
//    private Long organizerId;
//
//    @Builder.Default
//    @Column(
//            name = "organizer_commission_rate",
//            nullable = false,
//            precision = 5,
//            scale = 2
//    )
//    private BigDecimal organizerCommissionRate =
//            new BigDecimal("10.00");

    @Enumerated(EnumType.STRING)
    @Column(name = "winner_selection", nullable = false, length = 30)
    private WinnerSelectionMode winnerSelection;

    @Enumerated(EnumType.STRING)
    @Column(name = "interest_payment_mode", nullable = false, length = 30)
    private InterestPaymentMode interestPaymentMode;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(name = "total_duration")
    private Integer totalDuration;

    @Column(name = "description", length = 500)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private GroupStatus status;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "deleted", nullable = false)
    @Builder.Default
    private boolean deleted = false;

    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

}
