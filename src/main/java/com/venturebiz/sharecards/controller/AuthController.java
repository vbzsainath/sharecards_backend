package com.venturebiz.sharecards.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.venturebiz.sharecards.dto.AuthResponse;
import com.venturebiz.sharecards.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService service;

 
    @PostMapping("/signup/send-otp")
    public ResponseEntity<?> sendSignupOtp(@RequestParam String phoneNumber) {
        try {
            return ResponseEntity.ok(service.sendSignupOtp(phoneNumber));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }

    @PostMapping("/signup/verify-otp")
    public ResponseEntity<?> verifySignupOtp(@RequestParam String phoneNumber,
                                             @RequestParam String otp) {
        try {
            return ResponseEntity.ok(service.verifySignupOtp(phoneNumber, otp));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }

    // 🔹 LOGIN
    @PostMapping("/login/send-otp")
    public ResponseEntity<?> sendLoginOtp(@RequestParam String phoneNumber) {
        try {
            return ResponseEntity.ok(service.sendLoginOtp(phoneNumber));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }

    @PostMapping("/login/verify-otp")
    public ResponseEntity<?> verifyLoginOtp(@RequestParam String phoneNumber,
                                            @RequestParam String otp) {
        try {
            return ResponseEntity.ok(service.verifyLoginOtp(phoneNumber, otp));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Something went wrong");
        }
    }
}