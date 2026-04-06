package com.venturebiz.sharecards.serviceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.venturebiz.sharecards.model.BusinessCategory;
import com.venturebiz.sharecards.model.SubBusinessCategory;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.BusinessCategoryRespository;
import com.venturebiz.sharecards.respositoy.SubBusinessCategoryRespository;
import com.venturebiz.sharecards.respositoy.UserRepository;
import com.venturebiz.sharecards.service.SubBusinessCategoryService;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class SubBusinessCategoryServiceImp implements SubBusinessCategoryService {
	
	
	
	private final SubBusinessCategoryRespository businessCategoryRespository;
	
	private final BusinessCategoryRespository busCategoryRespository;

	
	private final UserRepository userRepository;

	@Override
	public void createdSub(Long catagoryId, String subCategoryName, Long userId) {
		 User createdBy = userRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));
		 
		 BusinessCategory category=busCategoryRespository.findById(catagoryId)
				 .orElseThrow(()-> new EntityNotFoundException("not found"));
		 
		 SubBusinessCategory subBusinessCategory=SubBusinessCategory.builder()
				 .businessCategory(category)
				 .createdBy(createdBy)
				 .subCategoryName(subCategoryName)
				 .build();
		 
		 businessCategoryRespository.save(subBusinessCategory);	
	}
	
	@Override
	public void update(Long id, Long categoryId, String subCategoryName, Long userId) {

	    SubBusinessCategory sub = businessCategoryRespository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Sub category not found"));



	    sub.setSubCategoryName(subCategoryName);

	  
	    if (categoryId != null) {
	        BusinessCategory category = busCategoryRespository.findById(categoryId)
	                .orElseThrow(() -> new RuntimeException("Category not found"));
	        sub.setBusinessCategory(category);
	    }

	   
	    User user = userRepository.findById(userId).orElse(null);
	    sub.setUpdatedBy(user);

	    businessCategoryRespository.save(sub);
	}
	
	@Override
	public List<SubBusinessCategory> getList(Long userId) {
	    return businessCategoryRespository.findAll();
	}

}
