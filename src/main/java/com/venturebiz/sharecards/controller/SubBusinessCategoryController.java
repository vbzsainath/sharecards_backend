package com.venturebiz.sharecards.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.venturebiz.sharecards.service.SubBusinessCategoryService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/user/SubBusinessCategory")
@AllArgsConstructor
public class SubBusinessCategoryController {
	
	
	private final SubBusinessCategoryService service;
	
	
	@PostMapping
	public String createSubCatagory(@RequestParam Long catagoryId, @RequestParam String subCategoryName, @AuthenticationPrincipal UserDetails userDetails) {
		try {
			 Long userId = Long.parseLong(userDetails.getUsername());
			service.createdSub(catagoryId, subCategoryName, userId);
			return "added successfully";
		}catch (Exception e) {
			return e.getMessage();
		}
	}

	@PutMapping("/{id}")
	public String updateSubCategory(
	        @PathVariable Long id,
	        @RequestParam(required = false) Long categoryId,
	        @RequestParam String subCategoryName,
	        @AuthenticationPrincipal UserDetails userDetails) {

	    try {
	        Long userId = Long.parseLong(userDetails.getUsername());
	        service.update(id, categoryId, subCategoryName, userId);
	        return "Updated successfully";
	    } catch (Exception e) {
	        e.printStackTrace(); // ADD THIS
	        return e.getMessage();
	    }
	}
	
	@GetMapping
	public ResponseEntity<?> getList(@AuthenticationPrincipal UserDetails userDetails) {
	    try {
	        Long userId = Long.parseLong(userDetails.getUsername());
	        return ResponseEntity.ok(service.getList(userId));
	    } catch (Exception e) {
	        return ResponseEntity.badRequest().body(e.getMessage());
	    }
	}
	
	
}
