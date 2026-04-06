package com.venturebiz.sharecards.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String phoneNumber) throws UsernameNotFoundException {

        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + phoneNumber));

        return new org.springframework.security.core.userdetails.User(
                user.getPhoneNumber(), 
                "",                     
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}