package com.example.ecom.Serive;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.ecom.Dto.Product;

public interface ProductSerivce {
	
	public Product saveProduct(Product product);

	public Boolean checkBytitle(String title);
	
	public List<Product> getAllProduct();
	
	public Boolean deleteProduct(int id);
	
	public Product getByIdProduct(int id);
	
	public Product updateProduct(Product product, MultipartFile file);
	
	public List<Product> getAllProductActiveProduct(String category);
	
	public List<Product> searchProduct(String ch);
	
	
}
