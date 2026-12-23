package in.bishiManagement.bishiGroup.controller;


import in.bishiManagement.bishiGroup.Service.BishiGroupService;
import in.bishiManagement.bishiGroup.constants.ApiConstants;
import in.bishiManagement.bishiGroup.dto.*;
import in.bishiManagement.bishiGroup.enums.GroupStatus;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


    @RestController
    @RequestMapping(ApiConstants.BISHI_GROUPS)
    @RequiredArgsConstructor
    public class BishiGroupController {

        private final BishiGroupService service;

        //create
        @PostMapping
        public ResponseEntity<ApiResponse<BishiGroupResponseDto>>create(@Valid @RequestBody BishiGroupRequestDto request) {

            BishiGroupResponseDto createBishiGroup = service.createBishiGroup(request);

            return ResponseEntity.
                          status(HttpStatus.CREATED)
                         .body(ApiResponse.success("Bishi group created successfully",createBishiGroup));
        }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BishiGroupResponseDto>>> getAll(
            @RequestParam(required = false) GroupStatus status,
            @RequestParam(required = false) String name,
            @ParameterObject  //for swagger purpose
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {

        PageResponse<BishiGroupResponseDto> groups = service.getAllBishiGroups(status, name, pageable);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("Bishi groups fetched successfully", groups));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<BishiGroupResponseDto>>getGroupById(@PathVariable Long id)
    {
        BishiGroupResponseDto response = service.getBishiById(id);
        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Bishi group fetched successfully",response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BishiGroupResponseDto>> updateBishiGroup(@PathVariable Long id,@Valid @RequestBody BishiGroupRequestDto request)
    {
         BishiGroupResponseDto updated = service.updateBishiGroup(id,request);

         return ResponseEntity.status(HttpStatus.OK)
                 .body(ApiResponse.success("Bishi group updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBishiGroup(@PathVariable Long id)
    {
        service.deleteBishiGroup(id);

        return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Bishi group deleted sucessfully",null));
    }

    @PatchMapping("{id}/status")
    public ResponseEntity<ApiResponse<BishiGroupResponseDto>> updatetatus(@PathVariable Long id ,
                                                                          @Valid @RequestBody StatusUpdateRequest request){
            BishiGroupResponseDto updated = service.updateStatus(id,request.getStatus());

            return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success("Status Updated successfully",updated));
    }

}


