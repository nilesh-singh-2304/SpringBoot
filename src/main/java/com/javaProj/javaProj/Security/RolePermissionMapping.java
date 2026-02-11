package com.javaProj.javaProj.Security;

import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.javaProj.javaProj.entity.Type.PermissionTypes;
import com.javaProj.javaProj.entity.Type.RoleTypes;

import static com.javaProj.javaProj.entity.Type.PermissionTypes.*;
import static com.javaProj.javaProj.entity.Type.RoleTypes.*;

public class RolePermissionMapping {

    private static final Map<RoleTypes , Set<PermissionTypes>> map = Map.of(
        PATIENT , Set.of(PATIENT_READ , PATIENT_WRITE , APPOINTMENT_WRITE),
        DOCTOR , Set.of(APPOINTMENT_DELETE , APPOINTMENT_WRITE , APPOINTMENT_READ , PATIENT_READ),
        ADMIN , Set.of(PATIENT_READ , PATIENT_WRITE , APPOINTMENT_WRITE , APPOINTMENT_DELETE , USER_MANAGE , REPORT_VIEW)
    );

    public static Set<SimpleGrantedAuthority> getAuthoritiesForRoles(RoleTypes role) {
        // TODO Auto-generated method stub
        return map.get(role).stream()
                    .map(permission -> new SimpleGrantedAuthority(permission.name()))
                    .collect(Collectors.toSet());
    }
}
