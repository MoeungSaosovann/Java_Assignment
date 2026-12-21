package org.assignment_group_1.backend_api.repository;

import org.assignment_group_1.backend_api.entity.RoleUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleUserRepository extends JpaRepository<RoleUser, Integer> {
}
