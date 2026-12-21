package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.RoleUserRepository;
import org.assignment_group_1.backend_api.repository.RoleRepository;
import org.assignment_group_1.backend_api.repository.UserRepository;
import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class RoleUserService extends CrudService<RoleUser, RoleUserRequestDTO, RoleUserResponseDTO> {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    public RoleUserService(RoleUserRepository repository, RoleRepository roleRepository, UserRepository userRepository) {
        super(repository, "RoleUser");
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    protected RoleUser newEntity() {
        return new RoleUser();
    }

    @Override
    protected void apply(RoleUser entity, RoleUserRequestDTO request) {
        entity.setRole(roleRepository.findById(request.roleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role", request.roleId())));
        entity.setUser(userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User", request.userId())));
    }

    @Override
    protected RoleUserResponseDTO toResponse(RoleUser entity) {
        return new RoleUserResponseDTO(entity.getId(), entity.getRole().getId(), entity.getUser().getId());
    }
}
