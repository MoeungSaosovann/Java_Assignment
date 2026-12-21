package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.RolePermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/role-permissions")
@Tag(name = "RolePermission")
public class RolePermissionController {
    private final RolePermissionService service;

    public RolePermissionController(RolePermissionService service) {
        this.service = service;
    }

    @Operation(summary = "Create RolePermission")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RolePermissionResponseDTO create(@Valid @RequestBody RolePermissionRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update RolePermission")
    @PutMapping("/{id}")
    public RolePermissionResponseDTO update(@PathVariable Integer id, @Valid @RequestBody RolePermissionRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get RolePermission by ID")
    @GetMapping("/{id}")
    public RolePermissionResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all RolePermission records")
    @GetMapping
    public List<RolePermissionResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated RolePermission records")
    @GetMapping("/page")
    public Page<RolePermissionResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete RolePermission")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
