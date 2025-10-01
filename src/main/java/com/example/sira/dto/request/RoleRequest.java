package com.example.sira.dto.request;

import com.example.sira.enums.ERole;
import lombok.Data;

@Data
public class RoleRequest {
    private long id;
    private ERole name;
    private String description;
}
