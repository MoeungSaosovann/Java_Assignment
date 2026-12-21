package org.assignment_group_1.backend_api.repository;

import org.assignment_group_1.backend_api.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
