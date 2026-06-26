package com.expensetracker.authservice.service;

import com.expensetracker.authservice.dto.UserInfoRequestDTO;
import com.expensetracker.authservice.entity.UserInfo;
import com.expensetracker.authservice.repository.UserInfoRespository;
import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class UserInfoServiceImpl  {

    private final UserInfoRespository userInfoRespository;
    private final PasswordEncoder passwordEncoder;
    public UserInfo checkIfUserExists(UserInfoRequestDTO userInfoRequestDTO) {
        return userInfoRespository.findByUserName(userInfoRequestDTO.getUserName()).orElse(null);
    }
    public Boolean signupUser(UserInfoRequestDTO userInfoRequestDTO) {
        UserInfo userInfo = checkIfUserExists(userInfoRequestDTO);
        if (Objects.nonNull(userInfo)) {
            throw new RuntimeException("User already exists, proceed login");
        }
         UserInfo user=userInfoRespository.save(UserInfo.builder().email(userInfo.getEmail()).password(passwordEncoder.encode(userInfo.getPassword())).roles(new HashSet<>()).build());
          return true;
    }

    }
