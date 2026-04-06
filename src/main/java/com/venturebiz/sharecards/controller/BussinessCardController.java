package com.venturebiz.sharecards.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.venturebiz.sharecards.dto.CreateBusinessCardDto;
import com.venturebiz.sharecards.model.BussinessCard;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.service.BussinessCardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user/business-card")
@RequiredArgsConstructor
public class BussinessCardController {

    private final BussinessCardService service;

  
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> create(
            @AuthenticationPrincipal UserDetails userDetails,
            @RequestPart("card") CreateBusinessCardDto dto,
            @RequestPart(value = "logo", required = false) MultipartFile logo,
            @RequestPart(value = "physicalCard", required = false) MultipartFile physicalCard) {

        Long userId = Long.parseLong(userDetails.getUsername());

        return ResponseEntity.ok(
                service.createCard(dto, logo, physicalCard, userId)
        );
    }
}