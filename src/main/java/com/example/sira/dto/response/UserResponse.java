package com.example.sira.dto.response;

import lombok.Value;

import java.util.List;

@Value
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private String phone;
    private String name;
    private List<RoleResponse> roles;
}
