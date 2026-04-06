package com.venturebiz.sharecards.service;

import java.util.List;

import org.jspecify.annotations.Nullable;

import com.venturebiz.sharecards.model.SubBusinessCategory;

public interface SubBusinessCategoryService {

	void createdSub(Long catagoryId, String subCategoryName, Long userId);

	void update(Long id, Long categoryId, String subCategoryName, Long userId);

	List<SubBusinessCategory> getList(Long userId);

	

}
