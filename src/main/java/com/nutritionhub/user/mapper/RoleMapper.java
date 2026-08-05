package com.nutritionhub.user.mapper;

import com.nutritionhub.user.dto.RoleResponse;
import com.nutritionhub.user.entity.Role;

import java.util.Objects;

public final class RoleMapper {

    private RoleMapper() {
        // Utility class
    }

    public static RoleResponse toRoleResponse(Role role) {

        Objects.requireNonNull(role, "Role cannot be null");
        return new RoleResponse(role.getId(),
                role.getCode(),
                role.getDisplayName(),
                role.getDescription(),
                role.isActive()
        );
    }
}
