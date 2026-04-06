package com.venturebiz.sharecards.respositoy;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.venturebiz.sharecards.dto.MyProfileDto;
import com.venturebiz.sharecards.model.Profile;
import com.venturebiz.sharecards.model.User;

public interface profileRespository extends JpaRepository<Profile, Long> {

    boolean existsByCreatedBy(User user);

    boolean existsByEmail(String email);
    
    
    @Query("SELECT new com.venturebiz.sharecards.dto.MyProfileDto(" +
    	       "p.id, p.firstName, p.middleName, p.lastName, p.email, u.phoneNumber) " +
    	       "FROM Profile p JOIN p.user u " +
    	       "WHERE u.id = :userId")
    	MyProfileDto getMyProfile(@Param("userId") Long userId);
    
    Optional<Profile> findByUserId(Long userId);
    
    
}
