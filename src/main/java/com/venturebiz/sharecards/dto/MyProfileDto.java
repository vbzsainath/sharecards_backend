package com.venturebiz.sharecards.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MyProfileDto {
	
	
	 	private Long profileId;
	    private String firstName;
	    private String middleName;
	    private String lastName;
	    private String email;
	    private String phoneNumber;
	    
}
