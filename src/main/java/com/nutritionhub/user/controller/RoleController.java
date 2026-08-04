package com.nutritionhub.user.controller;

import com.nutritionhub.common.dto.ApiResponse;
import com.nutritionhub.user.dto.CreateRoleRequest;
import com.nutritionhub.user.dto.RoleResponse;
import com.nutritionhub.user.entity.Role;
import com.nutritionhub.user.mapper.RoleMapper;
import com.nutritionhub.user.service.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RoleResponse>> createRole(@RequestBody CreateRoleRequest request) {

        Role role = roleService.createRole(request.getCode(),
                request.getDisplayName(),
                request.getDescription());

                RoleResponse response = RoleMapper.toResponse(role);

                return ResponseEntity.status(HttpStatus.CREATED).body(
                        ApiResponse.<RoleResponse>builder()
                                .success(true)
                                .message("Role created successfully")
                                .data(response)
                                .timestamp(Instant.now())
                                .build()
                );
   }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RoleResponse>>> {



    }

}
