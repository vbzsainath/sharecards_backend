package com.venturebiz.sharecards.service;

import com.venturebiz.sharecards.dto.MyProfileDto;
import com.venturebiz.sharecards.dto.ProfileDto;

public interface Profileservice {

    void createProfile(ProfileDto dto, Long userId);

	MyProfileDto getMyprofile(Long userId);

	void updateProfile(MyProfileDto dto, Long userId);
}