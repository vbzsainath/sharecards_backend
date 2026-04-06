package com.venturebiz.sharecards.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.venturebiz.sharecards.dto.MyProfileDto;
import com.venturebiz.sharecards.dto.ProfileDto;
import com.venturebiz.sharecards.service.Profileservice;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final Profileservice profileservice;

    @PostMapping
    public ResponseEntity<?> createProfile(@AuthenticationPrincipal UserDetails userDetails,
                                           @RequestBody  ProfileDto dto) {
        try {
            Long userId = Long.parseLong(userDetails.getUsername());

            profileservice.createProfile(dto, userId);

            return ResponseEntity.ok(
                    Map.of("message", "Profile created successfully")
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Something went wrong"));
        }
    }
    
    
 @GetMapping
 public ResponseEntity<?>getMyProfile(@AuthenticationPrincipal UserDetails userDetails){
	 try {
		 Long userId = Long.parseLong(userDetails.getUsername());
		 MyProfileDto dto=profileservice.getMyprofile(userId);
		 return ResponseEntity.ok(dto);
	 }catch (Exception e) {
		return ResponseEntity.badRequest().body(e.getMessage());
	}
 }
 
 @PutMapping
 public ResponseEntity<?>upateProfile(@AuthenticationPrincipal UserDetails userDetails, @RequestBody MyProfileDto dto){
	 try {
		 
		 Long userId = Long.parseLong(userDetails.getUsername());
		 profileservice.updateProfile(dto, userId);
		return ResponseEntity.ok("profle update successfully"); 
	 }catch (Exception e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
	}
 }
}