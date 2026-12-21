package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.RoleMenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/role-menus")
@Tag(name = "RoleMenu")
public class RoleMenuController {
    private final RoleMenuService service;

    public RoleMenuController(RoleMenuService service) {
        this.service = service;
    }

    @Operation(summary = "Create RoleMenu")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleMenuResponseDTO create(@Valid @RequestBody RoleMenuRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update RoleMenu")
    @PutMapping("/{id}")
    public RoleMenuResponseDTO update(@PathVariable Integer id, @Valid @RequestBody RoleMenuRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get RoleMenu by ID")
    @GetMapping("/{id}")
    public RoleMenuResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all RoleMenu records")
    @GetMapping
    public List<RoleMenuResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated RoleMenu records")
    @GetMapping("/page")
    public Page<RoleMenuResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete RoleMenu")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
