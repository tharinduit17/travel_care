package com.example.sira.service;

import com.example.sira.dto.request.user.CtcUserSaveRequest;
import com.example.sira.dto.response.UserResponse;
import com.example.sira.entity.CtcUser;


public interface UserDaoService {
    CtcUser save(CtcUserSaveRequest saveRequest);
//    UserResponse getByUserName(String userName);
//    DAOUser save(UserSaveRequest user);

}
