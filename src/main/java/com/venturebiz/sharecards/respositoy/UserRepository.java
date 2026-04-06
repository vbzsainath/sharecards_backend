package com.venturebiz.sharecards.respositoy;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venturebiz.sharecards.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByPhoneNumber(String phoneNumber);
}
