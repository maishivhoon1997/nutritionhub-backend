package com.nutritionhub.user.service;

import com.nutritionhub.user.dto.RoleResponse;
import com.nutritionhub.user.entity.Role;
import com.nutritionhub.user.mapper.RoleMapper;
import com.nutritionhub.user.repository.RoleRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Transactional(readOnly = true)
    public List<RoleResponse> getActiveRoles() {

        return roleRepository.findByActiveTrue()
                .stream()
                .map(RoleMapper::toRoleResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<RoleResponse> getAllRoles() {

        return roleRepository.findAll()
                .stream()
                .map(RoleMapper::toRoleResponse)
                .toList();
    }



}
