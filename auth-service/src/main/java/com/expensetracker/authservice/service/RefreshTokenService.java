package com.expensetracker.authservice.service;

import com.expensetracker.authservice.entity.RefreshToken;
import com.expensetracker.authservice.entity.UserInfo;
import com.expensetracker.authservice.repository.RefreshTokenRepository;
import com.expensetracker.authservice.repository.UserInfoRespository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    private final UserInfoRespository userInfoRespository;

    public RefreshToken createRefreshToken(String username) {
        UserInfo userInfoFetched=userInfoRespository.findByUserName(username).orElseThrow(()->new RuntimeException("User not found"));
        RefreshToken refreshToken=RefreshToken.builder().userInfo(userInfoFetched).token(UUID.randomUUID().toString()).expriyDate(java.time.Instant.now().plusMillis(6000000)).build();
       return   refreshTokenRepository.save(refreshToken);
    }
    public RefreshToken verifyRefreshToken(String token) {
         RefreshToken refreshToken=refreshTokenRepository.findByRefreshToken(token).orElseThrow(()->new RuntimeException("Refresh token not found"));
         if(refreshToken.getExpriyDate().compareTo(Instant.now())<0){
              refreshTokenRepository.delete(refreshToken);
              throw new RuntimeException("Refresh token expired, Login again");
         }
         return refreshToken;
    }
    public Optional<RefreshToken> getRefreshToken(String token) {
        return refreshTokenRepository.findByRefreshToken(token);
    }
}
