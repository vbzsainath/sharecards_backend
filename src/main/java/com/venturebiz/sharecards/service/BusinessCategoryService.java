package com.venturebiz.sharecards.service;

import java.util.List;

import com.venturebiz.sharecards.model.BusinessCategory;

public interface BusinessCategoryService {

	void create(Long userId, String categoryName);

	List<BusinessCategory> getList(Long userId);

}
