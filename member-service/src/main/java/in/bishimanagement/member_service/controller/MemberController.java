package in.bishimanagement.member_service.controller;




import in.bishimanagement.member_service.dto.*;
import in.bishimanagement.member_service.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Members", description = "Add members to Bishi groups and manage their details")
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService service;

    @Operation(
            summary = "Add a member to a group",
            description = "Creates a new member, or reuses the existing one if the mobile number already exists, "
                    + "and links them to the given group. Member number and initial payment are set by the system.")
    //create
    @PostMapping
    public ResponseEntity<ApiResponse<MemberResponseDto>> create(
            @Valid @RequestBody MemberRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Member added successfully", service.create(request)));
    }

    @Operation(
            summary = "List members",
            description = "Returns one row per member per group. Filter by group id, search by name, and page through the results.")
    //get all member in a group, can also filter by name
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<MemberResponseDto>>> getAll(
            @RequestParam(required = false) Long groupId,
            @RequestParam(required = false) String name,
            @ParameterObject
            @PageableDefault(size = 10, sort = "memberNumber", direction = Sort.Direction.ASC) Pageable pageable) {
        return ResponseEntity.ok(ApiResponse.success("Members fetched successfully",
                service.getAll(groupId, name, pageable)));
    }

    @Operation(
            summary = "Get member details",
            description = "Returns one person with all the groups they belong to.")
    //get all detail about one member using ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<MemberDetailResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success("Member fetched successfully", service.getById(id)));
    }

    @Operation(
            summary = "Update member details",
            description = "Changes personal details only. The group link cannot be changed here.")
    //update
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MemberDetailResponse>> update(
            @PathVariable Long id, @Valid @RequestBody MemberUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Member updated successfully",
                service.update(id, request)));
    }

    @Operation(
            summary = "Change member status",
            description = "Sets ACTIVE or INACTIVE. An INACTIVE member cannot be added to new groups.")
    //for updating status
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<MemberDetailResponse>> updateStatus(
            @PathVariable Long id, @Valid @RequestBody StatusUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Member status updated successfully",
                service.updateStatus(id, request.getStatus())));
    }
}
