package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/roles")
@Tag(name = "Role")
public class RoleController {
    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @Operation(summary = "Create Role")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleResponseDTO create(@Valid @RequestBody RoleRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update Role")
    @PutMapping("/{id}")
    public RoleResponseDTO update(@PathVariable Integer id, @Valid @RequestBody RoleRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get Role by ID")
    @GetMapping("/{id}")
    public RoleResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all Role records")
    @GetMapping
    public List<RoleResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated Role records")
    @GetMapping("/page")
    public Page<RoleResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete Role")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @Operation(summary = "List roles linked to a user")
    @GetMapping("/user/{userId}")
    public List<RoleResponseDTO> byUser(@PathVariable Integer userId) {
        return service.getAllDataRoleByUserId(userId);
    }
}
