package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.RoleRepository;

import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RoleService extends CrudService<Role, RoleRequestDTO, RoleResponseDTO> {
    private final RoleRepository roleRepository;

    public RoleService(RoleRepository repository) {
        super(repository, "Role");
        this.roleRepository = repository;
    }

    @Override
    protected Role newEntity() {
        return new Role();
    }

    @Override
    protected void apply(Role entity, RoleRequestDTO request) {
        entity.setName(request.name());
        entity.setDescription(request.description());
    }

    @Override
    protected RoleResponseDTO toResponse(Role entity) {
        return new RoleResponseDTO(entity.getId(), entity.getName(), entity.getDescription());
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public java.util.List<RoleResponseDTO> getAllDataRoleByUserId(Integer userId) {
        return roleRepository.findAllRolesByUserId(userId).stream().map(this::toResponse).toList();
    }
}
