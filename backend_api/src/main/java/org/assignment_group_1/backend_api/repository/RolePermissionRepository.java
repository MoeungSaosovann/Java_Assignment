package org.assignment_group_1.backend_api.repository;

import org.assignment_group_1.backend_api.entity.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RolePermissionRepository extends JpaRepository<RolePermission, Integer> {
}
