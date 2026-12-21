package org.assignment_group_1.backend_api.dto;

import jakarta.validation.constraints.*;

public record RoleMenuRequestDTO(
    @NotNull @Positive Integer roleId,
    @NotNull Integer menuId
) {}
