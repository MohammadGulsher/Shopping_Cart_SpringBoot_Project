package com.example.ecom.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ecom.Dto.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer>{

	public Boolean existsByName(String name);
	
	public List<Category> findByIsActiveTrue();
}
