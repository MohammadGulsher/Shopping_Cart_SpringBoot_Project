package com.example.ecom.SeriveImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecom.Dto.Product;
import com.example.ecom.Repository.ProductRepository;
import com.example.ecom.Serive.ProductSerivce;

@Service
public class ProductServiceImpl implements ProductSerivce{

	@Autowired
	private ProductRepository productRepository;
	
	@Override
	public Product saveProduct(Product product) {
		
		return productRepository.save(product);
	}

	@Override
	public Boolean checkBytitle(String title) {
		return productRepository.existsByTitle(title);
	}

	@Override
	public List<Product> getAllProduct() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

	@Override
	public Boolean deleteProduct(int id) {
		Product pro=productRepository.findById(id).orElse(null);
		if(!ObjectUtils.isEmpty(pro))
		{
			productRepository.delete(pro);
			return true;
		}
		return false;
	}

	@Override
	public Product getByIdProduct(int id) {
		Product pro=productRepository.findById(id).orElse(null);
		return pro;
	}

	@Override
	public Product updateProduct(Product product, MultipartFile file) {
		Product dbPorduct=getByIdProduct(product.getId());
		String imageName=file.isEmpty() ? dbPorduct.getImage():file.getOriginalFilename();
		dbPorduct.setImage(imageName);
		dbPorduct.setTitle(product.getTitle());
		dbPorduct.setDesccription(product.getDesccription());
		dbPorduct.setCategory(product.getCategory());
		dbPorduct.setPrice(product.getPrice());
		dbPorduct.setIsActive(product.getIsActive());
		dbPorduct.setStock(product.getStock());
		
		dbPorduct.setDiscount(product.getDiscount());
		
		//Discount ka Logic 5=100*(5/100); 100-5;
		Double discount=product.getPrice()*(product.getDiscount()/100.0);
		Double discountPrice=product.getPrice()-discount;
		dbPorduct.setPrice(discountPrice);
		
		
		Product updateProduct=productRepository.save(dbPorduct);
		if(!ObjectUtils.isEmpty(updateProduct)) {
			return product;
		}
		return null;
	}

	@Override
	public List<Product> getAllProductActiveProduct(String category) {
		List<Product> products=null;
		if(ObjectUtils.isEmpty(category))
		{
			products=productRepository.findByIsActiveTrue();
		}
		else
		{
			products=productRepository.findByCategory(category);
		}
		return products;
	}

	@Override
	public List<Product> searchProduct(String ch) {
		List<Product> product=productRepository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(ch, ch);
		return product;
	}

	

}
