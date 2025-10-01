package com.example.sira.service;

import com.example.sira.dto.request.user.CtcUserSaveRequest;
import com.example.sira.entity.CtcUser;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public interface UserDetailsDaoService{
    UserDetails findByUserName(String userName);
}
