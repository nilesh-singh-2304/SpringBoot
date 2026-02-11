package com.javaProj.javaProj.Security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.javaProj.javaProj.repository.UserRepository;

import lombok.RequiredArgsConstructor;

//is baar userdetails inmemory m store krne ki jagah , hm userdetails ko database m store krenge , toh uske liye hme ek custom userdetails service create krna hoga , jisme hm userdetails ko database se fetch krke return krenge , taki DaoAuthenticationProvider use krke authentication process complete ho sake
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }
}
