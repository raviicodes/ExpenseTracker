package com.expensetracker.authservice.service;

import com.expensetracker.authservice.entity.UserInfo;
import com.expensetracker.authservice.repository.UserInfoRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
    private final UserInfoRespository userInfoRespository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         UserInfo userInfo= userInfoRespository.findByUserName(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
         return new CustomUserDetails(userInfo);
    }
}
