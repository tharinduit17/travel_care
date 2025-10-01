package com.example.sira.dto.response;

import lombok.Value;

@Value
public class UserDetailsResponse {
    private String id;
    private String username;
    private String password;
}
