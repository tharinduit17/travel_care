package com.example.sira.service.impl;


import com.example.sira.dto.request.RoleRequest;
import com.example.sira.dto.request.user.CtcUserSaveRequest;
import com.example.sira.entity.CtcUser;
import com.example.sira.entity.Role;
import com.example.sira.enums.Status;
import com.example.sira.exception.UserExistingException;
import com.example.sira.repository.UserRepository;
import com.example.sira.service.UserDaoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class UserDaoServiceImpl implements UserDaoService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder bcryptEncoder;

    @Override
    public CtcUser save(CtcUserSaveRequest saveRequest) {
        CtcUser user = userRepository.findByUserName(saveRequest.getUserName());
        if (user != null) {
            throw new UserExistingException("Username Is Existing!");
        }
        return userRepository.save(convertReq(saveRequest));
    }

    private CtcUser convertReq(CtcUserSaveRequest saveRequest) {
        CtcUser user = new CtcUser();
        user.setUserName(saveRequest.getUserName());
        user.setPassword(bcryptEncoder.encode(saveRequest.getPassword()));
        user.setSfcCode(saveRequest.getSfcCode());
        user.setFullName(saveRequest.getFullName());
        user.setUserActive(Status.ACTIVE);
        user.setRoles(convertReq(saveRequest.getRoles()));

        return user;
    }

    private Set<Role> convertReq(Set<RoleRequest> roleRequests) {
        Set<Role> roles=roleRequests.stream().map(UserDaoServiceImpl::convertRole).collect(Collectors.toSet());

        return roles;
    }

    private static Role convertRole(RoleRequest request) {
        Role role = new Role();
        role.setId(request.getId());
        role.setName(request.getName());
        role.setDescription(request.getDescription());

        return role;
    }



//    @Override
//    public DAOUser save(UserSaveRequest userSaveRequest) {
//        DAOUser user = userDaoRepository.findByUserName(userSaveRequest.getUsername());
//        if (user != null) {
//            throw new UserExistingException("Username Is Existing!");
//        }
//        return userDaoRepository.save(convertReq(userSaveRequest));
//    }


//    private DAOUser convertReq(UserSaveRequest saveRequest) {
//        DAOUser user = new DAOUser();
//        user.setUsername(saveRequest.getUsername());
//        user.setPassword(bcryptEncoder.encode(saveRequest.getPassword()));
//
//        return user;
//    }
}
