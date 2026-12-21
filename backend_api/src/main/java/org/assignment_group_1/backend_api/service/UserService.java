package org.assignment_group_1.backend_api.service;

import org.assignment_group_1.backend_api.entity.*;
import org.assignment_group_1.backend_api.dto.*;
import org.assignment_group_1.backend_api.repository.UserRepository;

import org.assignment_group_1.backend_api.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService extends CrudService<User, UserRequestDTO, UserResponseDTO> {

    public UserService(UserRepository repository) {
        super(repository, "User");
    }

    @Override
    protected User newEntity() {
        return new User();
    }

    @Override
    protected void apply(User entity, UserRequestDTO request) {
        entity.setNickName(request.nickName());
        entity.setUsername(request.username());
        entity.setPassword(request.password());
        entity.setAccountNonExpired(request.accountNonExpired() == null || request.accountNonExpired());
        entity.setAccountNonLocked(request.accountNonLocked() == null || request.accountNonLocked());
        entity.setCredentialsNonExpired(request.credentialsNonExpired() == null || request.credentialsNonExpired());
        entity.setEnabled(request.enabled() == null || request.enabled());
    }

    @Override
    protected UserResponseDTO toResponse(User entity) {
        return new UserResponseDTO(entity.getId(), entity.getNickName(), entity.getUsername(), entity.getAccountNonExpired(), entity.getAccountNonLocked(), entity.getCredentialsNonExpired(), entity.getEnabled());
    }
}
