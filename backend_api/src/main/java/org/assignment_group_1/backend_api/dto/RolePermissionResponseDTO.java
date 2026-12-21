package org.assignment_group_1.backend_api.dto;

public record RolePermissionResponseDTO(
    Integer id,
    Integer roleId,
    Integer permissionId
) {}
