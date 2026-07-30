package com.nutritionhub.user.service;

import com.nutritionhub.user.entity.Role;
import com.nutritionhub.user.repository.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Transactional
    public Role createRole(String code, String displayName, String description) {

        if(roleRepository.existsByCode(code)){
            throw new IllegalArgumentException("Role code already exists.");
        }
        Role role = new Role(code, displayName, description, true);
        return roleRepository.save(role);
    }

}
