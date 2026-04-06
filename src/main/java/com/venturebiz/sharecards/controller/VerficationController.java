package com.venturebiz.sharecards.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.venturebiz.sharecards.service.VerficationService;

import lombok.RequiredArgsConstructor;
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/user/verify")
public class VerficationController {

    private final VerficationService service;

   

    @PostMapping("/email/request")
    public ResponseEntity<?> requestEmailChange(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String newEmail) {

        try {
            Long userId = Long.parseLong(userDetails.getUsername());

            String response = service.requestEmailChange(userId, newEmail);

            return ResponseEntity.ok(Map.of("message", response));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Something went wrong"));
        }
    }

    @PostMapping("/email/confirm")
    public ResponseEntity<?> confirmEmail(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestParam String otp) {

        try {
            Long userId = Long.parseLong(userDetails.getUsername());

            String response = service.confirmEmail(userId, otp);

            return ResponseEntity.ok(Map.of("message", response));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Something went wrong"));
        }
    }

   
}