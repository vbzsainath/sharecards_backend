package com.venturebiz.sharecards.serviceImp;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.venturebiz.sharecards.model.Profile;
import com.venturebiz.sharecards.respositoy.profileRespository;
import com.venturebiz.sharecards.service.VerficationService;
import com.venturebiz.sharecards.util.EmailServiceImp;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class VerficationServiceImp implements VerficationService {

    private final profileRespository repository;
    private final EmailServiceImp emailService;

    // ================= EMAIL =================

    @Override
    public String requestEmailChange(Long userId, String newEmail) {
        try {
            Profile profile = repository.findByUserId(userId)
                    .orElseThrow(() -> new RuntimeException("Profile not found"));

            String otp = generateOtp();

            profile.setPendingEmail(newEmail);
            profile.setEmailVerified(false);
            profile.setEmailOtp(otp);
            profile.setEmailOtpExpiry(LocalDateTime.now().plusMinutes(5));

            repository.save(profile);
            System.out.println(otp     +"       "+newEmail);
         // ✅ Send Email
            emailService.sendOtpEmail(newEmail, otp);

            return "OTP sent to email";

        } catch (Exception e) {
            throw new RuntimeException("Failed to request email change: " + e.getMessage());
        }
    }

    @Override
    public String confirmEmail(Long userId, String otp) {
        try {
            Profile profile = repository.findByUserId(userId)
                    .orElseThrow(() -> new RuntimeException("Profile not found"));

            if (profile.getEmailOtp() == null) {
                throw new RuntimeException("No OTP request found");
            }

            if (!otp.equals(profile.getEmailOtp())) {
                throw new RuntimeException("Invalid OTP");
            }

            if (profile.getEmailOtpExpiry().isBefore(LocalDateTime.now())) {
                throw new RuntimeException("OTP expired");
            }

            profile.setEmail(profile.getPendingEmail());
            profile.setPendingEmail(null);
            profile.setEmailVerified(true);
            profile.setEmailOtp(null);

            repository.save(profile);

            return "Email updated successfully";

        } catch (Exception e) {
            throw new RuntimeException("Email verification failed: " + e.getMessage());
        }
    }

 

    private String generateOtp() {
        return String.valueOf((int)(Math.random() * 900000) + 100000);
    }
}