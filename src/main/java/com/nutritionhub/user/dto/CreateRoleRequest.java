package com.nutritionhub.user.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CreateRoleRequest {

    private String code;
    private String displayName;
    private String description;

}
