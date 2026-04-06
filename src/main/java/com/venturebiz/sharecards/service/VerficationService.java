package com.venturebiz.sharecards.service;

public interface VerficationService {

	String requestEmailChange(Long profileId, String newEmail);

	String confirmEmail(Long profileId, String otp);

	

}
