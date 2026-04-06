package com.venturebiz.sharecards.service;

import com.venturebiz.sharecards.dto.AuthResponse;

public interface AuthService {

    String sendSignupOtp(String phoneNumber);

    AuthResponse verifySignupOtp(String phoneNumber, String otp);

    String sendLoginOtp(String phoneNumber);

    AuthResponse verifyLoginOtp(String phoneNumber, String otp);
}