package com.example.ecom.Serive;

import java.util.List;

import com.example.ecom.Dto.Category;

public interface CategoryService {

	public Category saveCategory(Category category);
	
	public Boolean checkByName(String name);
	
	public List<Category> getAllCategory();
	
	public Boolean deleteCategory(int id);
	
	public Category getByCategoryId(int id);
	
	public List<Category> getAllActiveCategory();
	
}
