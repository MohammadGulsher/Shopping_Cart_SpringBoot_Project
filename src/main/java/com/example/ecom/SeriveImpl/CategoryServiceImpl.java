package com.example.ecom.SeriveImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.example.ecom.Dto.Category;
import com.example.ecom.Repository.CategoryRepository;
import com.example.ecom.Serive.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService{

	@Autowired
	private CategoryRepository categoryRepository;
	
	@Override
	public Category saveCategory(Category category) {
		
		return categoryRepository.save(category);
	}

	@Override
	public Boolean checkByName(String name) {
		return categoryRepository.existsByName(name);
	}

	@Override
	public List<Category> getAllCategory() {
		return categoryRepository.findAll();
	}

	@Override
	public Boolean deleteCategory(int id) {
		Category category=categoryRepository.findById(id).orElse(null);
		if(!ObjectUtils.isEmpty(category))
		{
			categoryRepository.delete(category);
			return true;
		}
		return false;
	}

	@Override
	public Category getByCategoryId(int id) {
		Category category=categoryRepository.findById(id).orElse(null);
		return category;
	}

	@Override
	public List<Category> getAllActiveCategory() {
	List<Category> cate=categoryRepository.findByIsActiveTrue();
		return cate;
	}

}
