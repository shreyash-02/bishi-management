package in.bishimanagement.member_service.client;

import in.bishimanagement.member_service.dto.GroupApiResponse;
import in.bishimanagement.member_service.dto.GroupInfo;
import in.bishimanagement.member_service.exception.ResourceNotFoundException;
import in.bishimanagement.member_service.exception.ServiceUnavailableException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class GroupServiceClient {

    private final RestClient restClient;

    public GroupServiceClient(@Value("${app.group-service.url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public GroupInfo getGroup(Long groupId) {
        try {
            GroupApiResponse response = restClient.get()
                    .uri("/api/bishi-groups/{id}", groupId)
                    .headers(h -> {
                        String auth = currentAuthorizationHeader();
                        if (auth != null) h.set(HttpHeaders.AUTHORIZATION, auth);
                    })
                    .retrieve()
                    .body(GroupApiResponse.class);

            if (response == null || response.getData() == null) {
                throw new ServiceUnavailableException("Empty response from group service");
            }
            return response.getData();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResourceNotFoundException("Bishi group", groupId);
        } catch (HttpClientErrorException e) {          // 401 / 403 etc.
            throw new ServiceUnavailableException("Group service rejected the request: " + e.getStatusCode());
        } catch (ResourceAccessException e) {           // group service is down
            throw new ServiceUnavailableException("Group service is not reachable");
        }

    }

    // forwards the caller's own token to the group service
    private String currentAuthorizationHeader() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attrs) {
            return attrs.getRequest().getHeader(HttpHeaders.AUTHORIZATION);
        }
        return null;
    }
}
