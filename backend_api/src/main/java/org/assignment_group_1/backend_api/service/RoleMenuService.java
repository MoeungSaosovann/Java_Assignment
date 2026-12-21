package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.RoleMenuRepository;
import org.assignment_group_1.backend_api.repository.RoleRepository;
import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RoleMenuService extends CrudService<RoleMenu, RoleMenuRequestDTO, RoleMenuResponseDTO> {
    private final RoleRepository roleRepository;

    public RoleMenuService(RoleMenuRepository repository, RoleRepository roleRepository) {
        super(repository, "RoleMenu");
        this.roleRepository = roleRepository;
    }

    @Override
    protected RoleMenu newEntity() {
        return new RoleMenu();
    }

    @Override
    protected void apply(RoleMenu entity, RoleMenuRequestDTO request) {
        entity.setRole(roleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role", request.roleId())));
        entity.setMenuId(request.menuId());
    }

    @Override
    protected RoleMenuResponseDTO toResponse(RoleMenu entity) {
        return new RoleMenuResponseDTO(entity.getId(), entity.getRole().getId(), entity.getMenuId());
    }
}
