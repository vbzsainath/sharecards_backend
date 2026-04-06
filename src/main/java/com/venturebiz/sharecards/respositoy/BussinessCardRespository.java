package com.venturebiz.sharecards.respositoy;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venturebiz.sharecards.model.BussinessCard;

public interface BussinessCardRespository extends JpaRepository<BussinessCard, Long> {

	
	 List<BussinessCard> findByUserId(Long userId);
}
