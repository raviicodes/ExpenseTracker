package com.expensetracker.authservice.repository;

import com.expensetracker.authservice.entity.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserInfoRespository extends JpaRepository<UserInfo,Integer> {
    Optional<UserInfo> findByUserName(String userName);
}
