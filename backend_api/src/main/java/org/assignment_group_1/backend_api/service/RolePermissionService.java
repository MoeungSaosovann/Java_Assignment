package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.RolePermissionRepository;
import org.assignment_group_1.backend_api.repository.RoleRepository;
import org.assignment_group_1.backend_api.repository.PermissionRepository;
import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RolePermissionService extends CrudService<RolePermission, RolePermissionRequestDTO, RolePermissionResponseDTO> {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RolePermissionService(RolePermissionRepository repository, RoleRepository roleRepository, PermissionRepository permissionRepository) {
        super(repository, "RolePermission");
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    @Override
    protected RolePermission newEntity() {
        return new RolePermission();
    }

    @Override
    protected void apply(RolePermission entity, RolePermissionRequestDTO request) {
        entity.setRole(roleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role", request.roleId())));
        entity.setPermission(permissionRepository.findById(request.permissionId())
                .orElseThrow(() -> new ResourceNotFoundException("Permission", request.permissionId())));
    }

    @Override
    protected RolePermissionResponseDTO toResponse(RolePermission entity) {
        return new RolePermissionResponseDTO(entity.getId(), entity.getRole().getId(), entity.getPermission().getId());
    }
}
