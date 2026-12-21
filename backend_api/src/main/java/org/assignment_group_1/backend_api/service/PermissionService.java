package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.PermissionRepository;

import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PermissionService extends CrudService<Permission, PermissionRequestDTO, PermissionResponseDTO> {
    private final PermissionRepository permissionRepository;

    public PermissionService(PermissionRepository repository) {
        super(repository, "Permission");
        this.permissionRepository = repository;
    }

    @Override
    protected Permission newEntity() {
        return new Permission();
    }

    @Override
    protected void apply(Permission entity, PermissionRequestDTO request) {
        entity.setName(request.name());
        entity.setDescription(request.description());
    }

    @Override
    protected PermissionResponseDTO toResponse(Permission entity) {
        return new PermissionResponseDTO(entity.getId(), entity.getName(), entity.getDescription());
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public java.util.List<PermissionResponseDTO> getAllDataPermissionByRoleId(Integer roleId) {
        return permissionRepository.findAllPermissionsByRoleId(roleId).stream().map(this::toResponse).toList();
    }
}
