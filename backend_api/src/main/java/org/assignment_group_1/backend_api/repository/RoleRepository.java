package org.assignment_group_1.backend_api.repository;

import org.assignment_group_1.backend_api.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Integer> {

    @org.springframework.data.jpa.repository.Query("SELECT ru.role FROM RoleUser ru WHERE ru.user.id = :userId")
    java.util.List<org.assignment_group_1.backend_api.entity.Role> findAllRolesByUserId(@org.springframework.data.repository.query.Param("userId") Integer userId);
}
