package com.nutritionhub.user.repository;

import com.nutritionhub.user.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {

    boolean existsByCode(String code);
}
