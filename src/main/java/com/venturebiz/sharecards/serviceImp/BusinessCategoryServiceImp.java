package com.venturebiz.sharecards.serviceImp;

import java.util.List;

import org.springframework.stereotype.Service;

import com.venturebiz.sharecards.model.BusinessCategory;
import com.venturebiz.sharecards.model.User;
import com.venturebiz.sharecards.respositoy.BusinessCategoryRespository;
import com.venturebiz.sharecards.respositoy.UserRepository;
import com.venturebiz.sharecards.service.BusinessCategoryService;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class BusinessCategoryServiceImp implements BusinessCategoryService {
	
	
	private final BusinessCategoryRespository businessCategoryRespository;
	
	
	private final UserRepository userRepository;

	@Override
	public void create(Long userId, String categoryName) {
		  User user = userRepository.findById(userId)
	                .orElseThrow(() -> new RuntimeException("User not found"));
		  
		  BusinessCategory category=BusinessCategory.builder()
				  .categoryName(categoryName)
				  .createdBy(user)
				  .build();
		  businessCategoryRespository.save(category);
		  
		
	}

	@Override
	public List<BusinessCategory> getList(Long useId) {
		 User user = userRepository.findById(useId)
	                .orElseThrow(() -> new RuntimeException("User not found"));
		
		List<BusinessCategory>list=businessCategoryRespository.findAll();
		if(list.isEmpty()) {
			throw  new NullPointerException("no categorys");
			
		}
		return list;
			
	}
	

	
	
}
