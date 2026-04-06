package com.venturebiz.sharecards.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.venturebiz.sharecards.model.BusinessCategory;

import com.venturebiz.sharecards.service.BusinessCategoryService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
 @RequestMapping("/api/user/BusinessCategory")
public class BusinessCategoryController {
	
	
	private final BusinessCategoryService service;
	
	
	
	
	@PostMapping
	public String createBusinessCategory(@AuthenticationPrincipal UserDetails userDetails, @RequestParam String categoryName) {
		try {
			 Long userId = Long.parseLong(userDetails.getUsername());

			service.create(userId, categoryName);
			return "creadetd successfully created";
		}catch (Exception e) {
		return e.getMessage();
		}
	}
	
	@GetMapping
	public ResponseEntity<?>getLis(@AuthenticationPrincipal UserDetails userDetails){
		try {
			 Long userId = Long.parseLong(userDetails.getUsername());
			List<BusinessCategory> list = service.getList(userId);
			return ResponseEntity.ok(list);
		}catch (Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	
}
