package org.assignment_group_1.backend_api.dto;

public record UserResponseDTO(
    Integer id,
    String nickName,
    String username,
    Boolean accountNonExpired,
    Boolean accountNonLocked,
    Boolean credentialsNonExpired,
    Boolean enabled
) {}
