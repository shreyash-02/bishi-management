package in.bishimanagement.member_service.dto;

import in.bishimanagement.member_service.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MemberRequestDto {

    @NotBlank(message = "Full name is required")
    @Size(max = 150)
    private String fullName;

    @NotBlank(message = "Mobile number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Enter a valid 10 digit mobile number")
    private String mobile;

    @Email(message = "Invalid email")
    private String email;

    @Past(message = "Date of birth must be in the past")
    private LocalDate dateOfBirth;

    private Gender gender;

    @Size(max = 300)
    private String address;
    @Size(max = 100)
    private String city;
    @Size(max = 100)
    private String state;

    @Pattern(regexp = "^\\d{6}$", message = "Pincode must be 6 digits")
    private String pincode;

    private boolean loginAccess;

    // group part
    @NotNull(message = "Bishi group is required")
    private Long groupId;

    @NotNull(message = "Join month is required")
    @Min(value = 1, message = "Join month must be at least 1")
    private Integer joinMonth;

    @NotNull(message = "Joining date is required")
    private LocalDate joiningDate;

}
