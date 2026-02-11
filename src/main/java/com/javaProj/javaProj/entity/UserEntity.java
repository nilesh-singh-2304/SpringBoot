package com.javaProj.javaProj.entity;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.javaProj.javaProj.Security.RolePermissionMapping;
import com.javaProj.javaProj.entity.Type.AuthProviderType;
import com.javaProj.javaProj.entity.Type.RoleTypes;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserEntity implements UserDetails { // we want internally hmara userEntity DaoAuthProvider use krre , and username and password isi m se nikaale 
    //it internally uses UserDetails thus we need to implement UserDetails interface here , and override its methods , jisme hmara username and password return hoga , aur authorities bhi return hoga , jisme hmara role return hoga , isliye hmne yha pe role ka field bhi add kr diya hai
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password; 

    private String providerId;
    @Enumerated(EnumType.STRING)
    private AuthProviderType providerType;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    Set<RoleTypes> roles = new HashSet<>(); // roles are assigned to the user , and they are stored in this set

     @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // return List.of(); // or roles later
        //yeh accept krta hh list of granted authorities , but we need to implement this method to return the roles of the user
        //so hme roles ko ek esi chiz m convert krna h jo ki extend krta h granted authorities ko
        // return roles.stream()
        //             .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name()))
        //             .collect(Collectors.toSet());
        //roles btaane k lie 

        Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        roles.forEach(
            role -> {
                Set<SimpleGrantedAuthority> permissions = RolePermissionMapping.getAuthoritiesForRoles(role);
                authorities.addAll(permissions);      //adding all the permissions of the role to the authorities set
                authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name())); //adding role name to the authorities set
            }
        );

        return authorities;
    }

    //jse hmne roles bnaye hh , bilkul wse he hm ek permissions ka bhi type bna skte hh ki konsa use kis type ke operations ko perform kr skta h or kis type k nhi 


    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;   // ✅ FIX
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
