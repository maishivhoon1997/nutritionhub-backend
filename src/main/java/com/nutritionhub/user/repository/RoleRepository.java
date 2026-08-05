package com.nutritionhub.user.repository;

import com.nutritionhub.user.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {

    boolean existsByCode(String code);

    List<Role> findByActiveTrue();

//    List<Role> findAll(); // -- JpaRepository already provides:redeclare it, not adding any functionality. It just creates unnecessary noise in the interface.

}