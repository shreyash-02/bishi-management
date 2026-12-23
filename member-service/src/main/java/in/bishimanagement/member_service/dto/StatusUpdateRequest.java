package in.bishimanagement.member_service.dto;

import in.bishimanagement.member_service.enums.MemberStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NonNull;

@Data
public class StatusUpdateRequest {

    @NotNull(message = "status is required")
    private MemberStatus status;
}
