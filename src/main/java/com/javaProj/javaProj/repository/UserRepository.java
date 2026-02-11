package com.javaProj.javaProj.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.javaProj.javaProj.entity.UserEntity;
import com.javaProj.javaProj.entity.Type.AuthProviderType;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByProviderTypeAndProviderId(AuthProviderType provider, String providerId);

}
