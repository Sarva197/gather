package com.example.gather.service;

import com.example.gather.error.ErrorConstants;
import com.example.gather.exception.CustomAuthenticationException;
import com.example.gather.model.Users;
import com.example.gather.model.UserPrincipal;
import com.example.gather.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    final private UserRepository userRepository;
    public MyUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Users users = userRepository.findByEmail(email);

        if(null == users){
            throw new CustomAuthenticationException(ErrorConstants.USER_NOT_FOUND.getMessage(), ErrorConstants.USER_NOT_FOUND.getStatusCode());
        }
        return new UserPrincipal(users);
    }
}
