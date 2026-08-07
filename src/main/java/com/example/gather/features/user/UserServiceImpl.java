package com.example.gather.features.user;

import com.example.gather.exception.ActionFailureException;
import com.example.gather.exception.CustomAuthenticationException;
import com.example.gather.model.Users;
import com.example.gather.repository.UserRepository;
import com.example.gather.service.JWTService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.example.gather.error.ErrorConstants;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserServiceImpl implements UserService{

    final private UserRepository userRepository;
    final private AuthenticationManager authenticationManager;
    final private BCryptPasswordEncoder bCryptPasswordEncoder;
    final private JWTService jwtService;

    public UserServiceImpl (UserRepository userRepository, AuthenticationManager authenticationManager, JWTService jwtService, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.bCryptPasswordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public Users register(Users user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        log.info("Registering user {}", user.getEmail());
        log.info("Saving User");
        return  userRepository.save(user);
    }

    public UserDto verify(Users user) {
        log.info("Verifying user {}", user.getEmail());
        try {
            Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword()));
            if (authentication.isAuthenticated()) {//here this condition is optional because the authenticate() will either return the authenticated object or throws the exception.
                log.debug("User {} authenticated", user.getUsername());
                var token = jwtService.generateToken(user.getEmail());
                return UserDto.builder()
                        .username(user.getUsername())
                        .email(user.getEmail())
                        .token(token)
                        .build();
            }
        } catch (BadCredentialsException e) {
            log.info("Invalid credentials {}", user.getEmail());
            throw new CustomAuthenticationException(ErrorConstants.INVALID_CREDENTIALS.getMessage(), ErrorConstants.INVALID_CREDENTIALS.getStatusCode());
        }
        return null;
    }
}
