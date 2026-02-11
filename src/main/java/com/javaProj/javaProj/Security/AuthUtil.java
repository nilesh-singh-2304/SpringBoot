package com.javaProj.javaProj.Security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import com.javaProj.javaProj.entity.UserEntity;
import com.javaProj.javaProj.entity.Type.AuthProviderType;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class AuthUtil {

    @Value("${jwt.secretKey}")
    private String jwtSecretKey;   

    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(UserEntity user){
        return Jwts.builder()
        .setSubject(user.getUsername())
        .claim("userId" , user.getId().toString())
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + 1000*60*10))
        .signWith(getSecretKey())
        .compact();
    }

    public String getUserNameFromToken(String token) {
    String claims = Jwts.parserBuilder()
            .setSigningKey(getSecretKey())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    return claims;

    }

    public AuthProviderType getProviderTypeFromRegistrationId(String regId){
        //switch case 
        switch(regId){
            case "google":
                return AuthProviderType.GOOGLE;
            case "github":
                return AuthProviderType.GITHUB;
            case "facebook":
                return AuthProviderType.FACEBOOK;
            case "twitter":
                return AuthProviderType.TWITTER;
            case "email":
                return AuthProviderType.EMAIL;
            default:
                return AuthProviderType.EMAIL;
        }
    }

    public String determineProviderIdFromOAuthProvider(OAuth2User user , String regId){
        //switch case
        switch(regId.toLowerCase()){
            case "google":
                return user.getAttributes().get("sub").toString();
            case "github":
                return user.getAttributes().get("id").toString();
            case "facebook":
                return user.getAttributes().get("sub").toString();
            case "twitter":
                return user.getAttributes().get("sub").toString();
            case "email":
                return user.getAttributes().get("email").toString();
            default:
                return user.getAttributes().get("email").toString();
        }
    }

    public String determineUsernameFromOAuth2User(OAuth2User user , String regId , String providerId){
        Object emailObj = user.getAttributes().get("email");
    if (emailObj != null) {
        String email = emailObj.toString();
        if (!email.isBlank()) {
            return email;
        }
    }

        return switch(regId.toLowerCase()){
            case "google" -> user.getAttributes().get("sub").toString();
            case "github" -> user.getAttributes().get("login").toString();
            case "facebook" -> user.getAttributes().get("name").toString();
            case "twitter" -> user.getAttributes().get("name").toString();
            case "email" -> user.getAttributes().get("email").toString();
            default -> providerId;    
        };
    }

}
