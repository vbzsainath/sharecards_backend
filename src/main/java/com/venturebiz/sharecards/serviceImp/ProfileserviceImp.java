package com.venturebiz.sharecards.serviceImp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.venturebiz.sharecards.dto.MyProfileDto;
import com.venturebiz.sharecards.dto.ProfileDto;
import com.venturebiz.sharecards.model.Profile;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.UserRepository;
import com.venturebiz.sharecards.respositoy.profileRespository;
import com.venturebiz.sharecards.service.Profileservice;

import lombok.RequiredArgsConstructor;

@Service
public class ProfileserviceImp implements Profileservice {
	@Autowired
    private  profileRespository profileRepository;
	@Autowired
    private  UserRepository userRepository;

    @Override
    @Transactional
    public void createProfile(ProfileDto dto, Long userId) {
    	System.out.println("userId : "+ userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (profileRepository.existsByCreatedBy(user)) {
            throw new RuntimeException("Profile already exists for this user");
        }
//        if (profileRepository.existsByEmail(dto.getEmail())) {
//            throw new RuntimeException("Email already in use");
//        }
        Profile profile = Profile.builder()
                .firstName(dto.getFirstName())
                .middleName(dto.getMiddleName())
                .lastName(dto.getLastName())
//                .email(dto.getEmail())
                .user(user)
                .createdBy(user)
                .build();

        profileRepository.save(profile);
    }

    @Override
    public MyProfileDto getMyprofile(Long userId) {

        MyProfileDto dto = profileRepository.getMyProfile(userId);

        if (dto == null) {
            throw new RuntimeException("update the profile");
        }
        return dto;
    }

  
    @Override
    public void updateProfile(MyProfileDto dto, Long userId) {

        
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

//        	user.setPhoneNumber(dto.getPhoneNumber());
        	
        	userRepository.save(user);
        Profile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

    
//        if (!profile.getEmail().equals(dto.getEmail()) &&
//                profileRepository.existsByEmail(dto.getEmail())) {
//            throw new RuntimeException("Email already in use");
//        }


        profile.setFirstName(dto.getFirstName());
        profile.setMiddleName(dto.getMiddleName());
        profile.setLastName(dto.getLastName());
//        profile.setEmail(dto.getEmail());


        profileRepository.save(profile);
    }
    

	 
}