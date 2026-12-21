package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.RoleUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/role-users")
@Tag(name = "RoleUser")
public class RoleUserController {
    private final RoleUserService service;

    public RoleUserController(RoleUserService service) {
        this.service = service;
    }

    @Operation(summary = "Create RoleUser")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleUserResponseDTO create(@Valid @RequestBody RoleUserRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update RoleUser")
    @PutMapping("/{id}")
    public RoleUserResponseDTO update(@PathVariable Integer id, @Valid @RequestBody RoleUserRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get RoleUser by ID")
    @GetMapping("/{id}")
    public RoleUserResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all RoleUser records")
    @GetMapping
    public List<RoleUserResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated RoleUser records")
    @GetMapping("/page")
    public Page<RoleUserResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete RoleUser")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
