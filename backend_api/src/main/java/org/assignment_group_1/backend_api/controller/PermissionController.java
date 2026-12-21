package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/permissions")
@Tag(name = "Permission")
public class PermissionController {
    private final PermissionService service;

    public PermissionController(PermissionService service) {
        this.service = service;
    }

    @Operation(summary = "Create Permission")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PermissionResponseDTO create(@Valid @RequestBody PermissionRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update Permission")
    @PutMapping("/{id}")
    public PermissionResponseDTO update(@PathVariable Integer id, @Valid @RequestBody PermissionRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get Permission by ID")
    @GetMapping("/{id}")
    public PermissionResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all Permission records")
    @GetMapping
    public List<PermissionResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated Permission records")
    @GetMapping("/page")
    public Page<PermissionResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete Permission")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @Operation(summary = "List permissions linked to a role")
    @GetMapping("/role/{roleId}")
    public List<PermissionResponseDTO> byRole(@PathVariable Integer roleId) {
        return service.getAllDataPermissionByRoleId(roleId);
    }
}
