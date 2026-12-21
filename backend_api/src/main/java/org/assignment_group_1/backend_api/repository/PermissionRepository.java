package org.assignment_group_1.backend_api.repository;

import org.assignment_group_1.backend_api.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Integer> {

    @org.springframework.data.jpa.repository.Query("SELECT rp.permission FROM RolePermission rp WHERE rp.role.id = :roleId")
    java.util.List<org.assignment_group_1.backend_api.entity.Permission> findAllPermissionsByRoleId(@org.springframework.data.repository.query.Param("roleId") Integer roleId);
}
