package org.assignment_group_1.backend_api.controller;

import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @Operation(summary = "Create User")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO create(@Valid @RequestBody UserRequestDTO request) {
        return service.create(request);
    }

    @Operation(summary = "Update User")
    @PutMapping("/{id}")
    public UserResponseDTO update(@PathVariable Integer id, @Valid @RequestBody UserRequestDTO request) {
        return service.update(id, request);
    }

    @Operation(summary = "Get User by ID")
    @GetMapping("/{id}")
    public UserResponseDTO getDataById(@PathVariable Integer id) {
        return service.getDataById(id);
    }

    @Operation(summary = "List all User records")
    @GetMapping
    public List<UserResponseDTO> getAllData() {
        return service.getAllData();
    }

    @Operation(summary = "List paginated User records")
    @GetMapping("/page")
    public Page<UserResponseDTO> getDataPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return service.getDataPagination(page, size);
    }

    @Operation(summary = "Delete User")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
