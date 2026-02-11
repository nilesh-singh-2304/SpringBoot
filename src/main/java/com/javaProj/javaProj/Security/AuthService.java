package com.javaProj.javaProj.Security;

import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.javaProj.javaProj.dto.LoginRequestDto;
import com.javaProj.javaProj.dto.LoginResponseDto;
import com.javaProj.javaProj.dto.SignupResponseDto;
import com.javaProj.javaProj.entity.PatientEntity;
import com.javaProj.javaProj.entity.UserEntity;
import com.javaProj.javaProj.entity.Type.AuthProviderType;
import com.javaProj.javaProj.entity.Type.RoleTypes;
import com.javaProj.javaProj.repository.PatientRepository;
import com.javaProj.javaProj.repository.UserRepository;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationConfiguration authenticationConfiguration;
    private final PatientRepository patientRepository;

    @PostConstruct
    public void init() throws Exception {
        this.authenticationManager = authenticationConfiguration.getAuthenticationManager();
    }
    

    public UserEntity signUpInternal(LoginRequestDto signupRequestDto , AuthProviderType authProviderType , String providerId){
        UserEntity user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        if(user != null) new BadCredentialsException("User Already Exist");

        user = UserEntity.builder()
                .username(signupRequestDto.getUsername())
                .providerId(providerId)
                .providerType(authProviderType)
                .roles(Set.of(RoleTypes.PATIENT))
                .build();

        if(authProviderType == AuthProviderType.EMAIL){
            user.setPassword(passwordEncoder.encode(signupRequestDto.getPassword()));
        }

        user =  userRepository.save(user);

        PatientEntity patient = PatientEntity.builder()
        .name(signupRequestDto.getUsername())
        .email(signupRequestDto.getUsername())
        .user(user)
        .build();

        patientRepository.save(patient);

        return user;

        
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        // TODO Auto-generated method stub
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        ); //ab yha ki auth req m jo hme bhjna hh voh hh username and password as we have made username and password field in LoginRequestDto class , toh hm loginRequestDto se username and password nikal ke authentication m pass kr denge , taki authentication process complete ho sake , aur agar authentication successful hota hai toh hme ek JWT token generate krna hoga , jisme hm user ki details ko encode krke token generate kr denge , aur us token ko response m bhej denge
        
        UserEntity user = (UserEntity) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);
        return new LoginResponseDto(token, user.getId());
    }

    @Transactional
    public ResponseEntity<LoginResponseDto> handleOAuthLoginRequest(OAuth2User user , String registrationId){
        //first fetch provider type and provider id from user object
        //save these info with the user
        //if user has an account , directly login
        //else first signup and then login

        AuthProviderType provider = authUtil.getProviderTypeFromRegistrationId(registrationId);
        String providerId = authUtil.determineProviderIdFromOAuthProvider(user, registrationId);

        UserEntity userr = userRepository.findByProviderTypeAndProviderId(provider , providerId).orElse(null);
        String email = user.getAttribute("email");

        UserEntity emailUser = userRepository.findByUsername(email).orElse(null);

        if(userr == null && emailUser == null){
            //signup
            String username = authUtil.determineUsernameFromOAuth2User(user, registrationId, providerId);
            userr = signUpInternal(new LoginRequestDto(username, null) , provider , providerId);
        } else if (user != null) {
            if(email != null && !email.isBlank() && !email.equals(userr.getUsername())){
                userr.setUsername(email);
                userRepository.save(userr);
            }
        }
        else{
            throw new BadCredentialsException("This email already exists with provider" + emailUser.getProviderType());
        }

        LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateAccessToken(userr) , userr.getId());
        return ResponseEntity.ok(loginResponseDto);
    }
    public SignupResponseDto signup(LoginRequestDto signupRequestDto){
        UserEntity user = userRepository.findByUsername(signupRequestDto.getUsername()).orElse(null);
        if(user != null) new BadCredentialsException("User Already Exist");

        user = userRepository.save(
            UserEntity.builder()
                .username(signupRequestDto.getUsername())
                .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                .providerType(AuthProviderType.EMAIL)
                .providerId(null)
                .roles(Set.of(RoleTypes.ADMIN))
                .build()
        );

        PatientEntity patient = PatientEntity.builder()
        .name(signupRequestDto.getUsername())
        .email(signupRequestDto.getUsername())
        .user(user)
        .build();

        patientRepository.save(patient);

        return new SignupResponseDto(user.getId(), user.getUsername());
    }
}
