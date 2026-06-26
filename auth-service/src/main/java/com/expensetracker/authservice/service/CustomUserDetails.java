package com.expensetracker.authservice.service;

import com.expensetracker.authservice.entity.UserInfo;
import com.expensetracker.authservice.entity.UserRole;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomUserDetails extends UserInfo implements UserDetails {
    private final String username;
    private final String password;
    private final Collection<? extends GrantedAuthority> authorities;

    public CustomUserDetails(UserInfo userInfo){
         this.username = userInfo.getUserName();
         this.password = userInfo.getPassword();
         List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
         for(UserRole userRole:userInfo.getRoles()){
             grantedAuthorities.add(new SimpleGrantedAuthority(userRole.getRoleName().toUpperCase()));
         }
         this.authorities = grantedAuthorities;

    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

    @Override
    public String getPassword() {
        return this.password;
    }
}
