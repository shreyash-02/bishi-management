package in.bishimanagement.member_service.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name="bishi_member",
         uniqueConstraints = {
                 @UniqueConstraint(name = "uk_group_member_number", columnNames = {"group_id", "member_number"}),
                 @UniqueConstraint(name = "uk_group_member", columnNames = {"group_id", "member_id"})
         })
public class BishiMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_id", nullable = false)   // id from the group service
    private Long groupId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "member_number", nullable = false)
    private Integer memberNumber;                    // 1..totalMembers, unique per group

    @Column(name = "join_month", nullable = false)
    private Integer joinMonth;

    @Column(name = "joining_date", nullable = false)
    private LocalDate joiningDate;

    @Column(name = "initial_payment", precision = 14, scale = 2)
    private BigDecimal initialPayment;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}
