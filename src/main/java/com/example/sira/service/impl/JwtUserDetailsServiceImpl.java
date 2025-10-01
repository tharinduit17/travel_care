package com.example.sira.service.impl;


import com.example.sira.entity.CtcUser;
import com.example.sira.repository.UserRepository;
import com.example.sira.service.UserDetailsDaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;


@Service(value = "userService")
public class JwtUserDetailsServiceImpl implements UserDetailsService, UserDetailsDaoService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails findByUserName(String userName) {
        CtcUser user = userRepository.findByUserName(userName);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + userName);
        }


//        MD5 md=new MD5();
//        md.cryptWithMD5(user.getPassword());
//        return new org.springframework.security.core.userdetails.User(user.getUserName(),  md.cryptWithMD5(user.getPassword()),
//                new ArrayList<>());

        return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(),
                new ArrayList<>());
    }


    @Override
    public UserDetails loadUserByUsername(String userName) throws UsernameNotFoundException {
        CtcUser user = userRepository.findByUserName(userName);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + userName);
        }
        return new org.springframework.security.core.userdetails.User(user.getUserName(), user.getPassword(),
                getAuthority(user));
    }

    private Set<SimpleGrantedAuthority> getAuthority(CtcUser user) {
        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        user.getRoles().forEach(role -> {
            authorities.add(new SimpleGrantedAuthority( role.getName().toString()));
        });
        return authorities;
    }



}
