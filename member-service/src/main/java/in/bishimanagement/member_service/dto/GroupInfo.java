package in.bishimanagement.member_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GroupInfo {

    private Long id;
    private String groupName;
    private Integer totalMembers;
    private Integer totalDuration;
    private String status;
    private BigDecimal monthlyAmount;
    private LocalDate startDate;
}
