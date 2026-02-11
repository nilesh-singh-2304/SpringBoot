package com.javaProj.javaProj.config;

import java.io.IOException;
import java.nio.file.AccessDeniedException;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.javaProj.javaProj.Security.JWTAuthFilter;
import com.javaProj.javaProj.Security.OAuth2SuccessHandler;
import com.javaProj.javaProj.entity.Type.PermissionTypes;
import com.javaProj.javaProj.entity.Type.RoleTypes;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Configuration
@RequiredArgsConstructor
@Slf4j
@EnableMethodSecurity             //to enable method level security
public class WebSecurityConfig {

    // @Bean
    // public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
    //     httpSecurity
    //             .formLogin(Customizer.withDefaults());

    //     return httpSecurity.build();
    // }
    //itn code m form login toh ab bhi kaam krega , but it will not be visible as we have disabled the security for all the endpoints in the application.properties file
    //saare routes yha tk public rhenge , koi bhi authentication nhi hoga , toh form login ka kya use hoga , isliye hmne yha se form login disable kr diya hai

    private final PasswordEncoder passwordEncoder;
    private final JWTAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final HandlerExceptionResolver handlerExceptionResolver;

    // @Bean
    // public AuthenticationManager authenticationManager(
    //         AuthenticationConfiguration config) throws Exception {
    //     return config.getAuthenticationManager();
    // }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
        .csrf(csrfConfig -> csrfConfig.disable())
        .sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/public/**" , "/auth/**").permitAll()  //isse is rout ko public bana diya hai , koi bhi is route ko access kr skta h , authentication ki jarurat nhi h
                    .requestMatchers("/admin/**").hasRole("ADMIN") //isse is route ko authenticated bana diya hai , iska matlab hai ki is route ko access krne ke liye authentication ki jarurat h , authorization ki jarurat nhi h , koi bhi user is route ko access kr skta h , bas usko authenticate toh krna hi hoga
                    .requestMatchers("/students/**").hasRole("ADMIN")
                    .anyRequest().authenticated()
                    // .requestMatchers(HttpMethod.DELETE , "/admin/**").hasAuthority(PermissionTypes.APPOINTMENT_DELETE.name())
                    //we can do things like this too on basis of permissions i.e. authorities
                    // .requestMatchers("/doctor/**").hasAnyRole("DOCTOR" , "ADMIN") //isse is route ko authenticated bana diya hai , iska matlab hai ki is route ko access krne ke liye authentication ki jarurat h , authorization ki jarurat nhi h , koi bhi user is route ko access kr skta h , bas usko authenticate toh krna hi hoga
                    // .requestMatchers("/stu/**").authenticated()
                    //requestMatchers se hm requests ko match kr skte h , ki kis request ko allow krna h , kis request ko deny krna h , kis request ko authentication krna h , kis request ko authorization krna h , etc. yha pe null diya hai toh iska matlab hai ki saari requests ko allow krna hoga
        )
        .addFilterBefore(jwtAuthFilter , UsernamePasswordAuthenticationFilter.class)   //issesaari http request ko authorize krna hoga , authentication krna hoga
                // .formLogin(Customizer.withDefaults());
        .oauth2Login(oAuth2 -> oAuth2
            .failureHandler(
            new AuthenticationFailureHandler() {
                @Override
                public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
                    // response.setStatus(HttpStatus.UNAUTHORIZED.value());
                    // response.getWriter().write("Invalid username or password");
                    log.error("oAuth2 error : {}" , exception.getLocalizedMessage());
                }

                }
            )
            .successHandler((AuthenticationSuccessHandler) oAuth2SuccessHandler)
        )
        .exceptionHandling(exceptionHandelingConfigurer -> 
            exceptionHandelingConfigurer.accessDeniedHandler((HttpServletRequest request , HttpServletResponse response , org.springframework.security.access.AccessDeniedException exception) -> {
                 handlerExceptionResolver.resolveException(request, response, httpSecurity, exception);
            })
        );
        return httpSecurity.build();
    }

    //we can implement secutiy on method level tooo
    //doing @PreAuthorize("hasRole('ADMIN") kinda things on methods in the sefvice layer

    // @Bean 
    // UserDetailsService UserDetalisService(){
    //     UserDetails user1 = User.withUsername("admin")
    //     .password(passwordEncoder.encode("admin"))   //hm passwords ko directly as a string store nhi kr skte h , usko encode krna hoga , isliye hmne password encoder ka use kiya hai , jisme hmne BCryptPasswordEncoder ka use kiya hai , jisme hmne password ko encode kr diya hai
    //     .roles("ADMIN") 
    //     .build();

    //     return new InMemoryUserDetailsManager(user1); //npw user ko in memory m store kr diya hai , isliye hmne InMemoryUserDetailsManager ka use kiya hai , jisme hmne user1 ko store kr diya hai
    // }
}
