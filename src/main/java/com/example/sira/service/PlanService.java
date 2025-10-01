package com.example.sira.service;

import com.example.sira.dto.request.user.UserSaveRequest;
import com.example.sira.entity.DAOUser;
import org.springframework.stereotype.Service;

@Service
public interface PlanService {
    DAOUser save(UserSaveRequest user);

}
