package com.nutritionhub.user.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateRoleResponse {

    private final Long id;

    private final String code;

    private final String displayName;

    private final String description;

    private final boolean active;
}
