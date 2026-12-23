package in.bishimanagement.member_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiErrorResponse {

    private final boolean success;
    private final int status;
    private final String message;
    private final Map<String, String> errors;   // field -> message, only for validation errors
    private final String path;
    private final LocalDateTime timestamp;
}
