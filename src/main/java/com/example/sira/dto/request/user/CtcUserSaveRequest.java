package com.example.sira.dto.request.user;

import com.example.sira.dto.request.RoleRequest;
import com.example.sira.entity.Role;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class CtcUserSaveRequest {
    private String userName;
    private String password;
    private String sfcCode;
    private String fullName;
    private Set<RoleRequest> roles;
//    private String sfcBrnCode;
//    private String sfcLevel;
//    private String slcBrnDesc;
//    private String division;
}
