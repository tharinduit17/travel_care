package com.example.sira.dto.response;

import lombok.Value;
import org.springframework.security.core.userdetails.User;

@Value
public class AuthTokenResponse {

//    private UserResponse user;
//    private String user;
    private User user;
    private String token;
}
