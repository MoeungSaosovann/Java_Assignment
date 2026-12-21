package org.assignment_group_1.backend_api.dto;

import jakarta.validation.constraints.*;

public record UserRequestDTO(
    String nickName,
    @NotBlank String username,
    @NotNull String password,
    Boolean accountNonExpired,
    Boolean accountNonLocked,
    Boolean credentialsNonExpired,
    Boolean enabled
) {}
