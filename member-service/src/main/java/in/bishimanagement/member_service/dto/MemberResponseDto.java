package in.bishimanagement.member_service.dto;

import in.bishimanagement.member_service.enums.Gender;
import in.bishimanagement.member_service.enums.MemberStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Data
public class MemberResponseDto {

    private Long memberId;
    private Long bishiMemberId;
    private Long groupId;
    private Integer memberNumber;
    private Integer joinMonth;
    private LocalDate joiningDate;
    private BigDecimal initialPayment;

    private String fullName;
    private String mobile;
    private String email;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private MemberStatus status;
    private boolean loginAccess;
    private LocalDateTime createdAt;
}
