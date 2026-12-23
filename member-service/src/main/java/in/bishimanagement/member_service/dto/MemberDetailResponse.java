package in.bishimanagement.member_service.dto;

import in.bishimanagement.member_service.enums.Gender;
import in.bishimanagement.member_service.enums.MemberStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class MemberDetailResponse {

    private Long memberId;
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
    private List<MembershipDto> memberships;

}
