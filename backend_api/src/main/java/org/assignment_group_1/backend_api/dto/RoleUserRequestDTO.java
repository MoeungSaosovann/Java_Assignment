package org.assignment_group_1.backend_api.dto;

import jakarta.validation.constraints.*;

public record RoleUserRequestDTO(
    @NotNull @Positive Integer roleId,
    @NotNull @Positive Integer userId
) {}
