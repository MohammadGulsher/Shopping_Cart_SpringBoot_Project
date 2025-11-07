package com.example.ecom.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.ecom.Dto.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{

	public Boolean existsByTitle(String title);
	
	public List<Product> findByIsActiveTrue();
	
	public List<Product> findByCategory(String category);

	List<Product> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String ch, String ch2);
}
