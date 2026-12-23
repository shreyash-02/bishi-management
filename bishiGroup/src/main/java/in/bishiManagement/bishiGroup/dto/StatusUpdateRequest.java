package in.bishiManagement.bishiGroup.dto;

import in.bishiManagement.bishiGroup.enums.GroupStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StatusUpdateRequest {

    @NotNull(message = "status is required")
    private GroupStatus status;
}
