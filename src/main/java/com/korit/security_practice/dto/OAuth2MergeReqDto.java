package com.korit.security_practice.dto;

import com.korit.security_practice.entity.OAuth2User;
import lombok.Data;

@Data
public class OAuth2MergeReqDto {
    private String email;
    private String password;
    private String provider;
    private String providerUserId;

    public OAuth2User toEntity(String email) {
        return OAuth2User.builder()
                .email(email)
                .provider(provider)
                .providerUserId(providerUserId)
                .build();
    }
}
