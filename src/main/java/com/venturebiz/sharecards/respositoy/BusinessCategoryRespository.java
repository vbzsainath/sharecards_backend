package com.venturebiz.sharecards.respositoy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venturebiz.sharecards.model.BusinessCategory;

public interface BusinessCategoryRespository extends JpaRepository<BusinessCategory, Long> {

}
