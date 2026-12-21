package org.assignment_group_1.backend_api.dto;

import jakarta.validation.constraints.*;

public record PermissionRequestDTO(
    @NotBlank String name,
    String description
) {}
