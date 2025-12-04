package com.korit.security_practice.dto;

import com.korit.security_practice.entity.OAuth2User;
import com.korit.security_practice.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Data
@AllArgsConstructor
public class OAuth2SignupReqDto {
    private String email;
    private String username;
    private String password;
    private String provider;
    private String providerUserId;

    public User toUserEntity(BCryptPasswordEncoder bCryptPasswordEncoder) {
        return User.builder()
                .username(username)
                .password(bCryptPasswordEncoder.encode(password))
                .email(email)
                .build();
    }

    public OAuth2User toOAuth2UserEntity(String email) {
        return OAuth2User.builder()
                .email(email)
                .provider(provider)
                .providerUserId(providerUserId)
                .build();
    }
}
