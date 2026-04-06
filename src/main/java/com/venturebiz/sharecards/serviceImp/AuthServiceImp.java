package com.venturebiz.sharecards.serviceImp;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.venturebiz.sharecards.dto.AuthResponse;
import com.venturebiz.sharecards.model.Role;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.UserRepository;
import com.venturebiz.sharecards.security.JwtService;
import com.venturebiz.sharecards.service.AuthService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImp implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

   
    private final Map<String, String> otpStore = new HashMap<>();

    @Override
    @Transactional
    public String sendSignupOtp(String phoneNumber) {

        if (userRepository.findByPhoneNumber(phoneNumber).isPresent()) {
            throw new RuntimeException("User already registered. Please login.");
        }

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        otpStore.put(phoneNumber, otp);
        System.out.println(otp);
        System.out.println(phoneNumber);

        return "Signup OTP sent";
    }

    @Override
    public AuthResponse verifySignupOtp(String phoneNumber, String otp) {

        String storedOtp = otpStore.get(phoneNumber);

        if (storedOtp == null) {
            throw new RuntimeException("OTP expired or not found");
        }

        if (!storedOtp.equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

       
        otpStore.remove(phoneNumber);

        User user = User.builder()
                .phoneNumber(phoneNumber)
                .role(Role.USER)
                .build();

        userRepository.save(user);

        String role = "ROLE_" + user.getRole().name();
        String token = jwtService.generateToken(user.getId(), role);

        return new AuthResponse(token, role, user.getPhoneNumber());
    }

    @Override
    public String sendLoginOtp(String phoneNumber) {

        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not registered"));

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        otpStore.put(phoneNumber, otp);
        System.out.println(otp);
        System.out.println(phoneNumber);

        return "Login OTP sent";
    }

    @Override
    @Transactional
    public AuthResponse verifyLoginOtp(String phoneNumber, String otp) {

        String storedOtp = otpStore.get(phoneNumber);

        if (storedOtp == null) {
            throw new RuntimeException("OTP expired or not found");
        }

        if (!storedOtp.equals(otp)) {
            throw new RuntimeException("Invalid OTP");
        }

        otpStore.remove(phoneNumber);

        User user = userRepository.findByPhoneNumber(phoneNumber)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String role = "ROLE_" + user.getRole().name();
        String token = jwtService.generateToken(user.getId(), role);

        return new AuthResponse(token, role, user.getPhoneNumber());
    }
}