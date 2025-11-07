package com.example.ecom.ForentedController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecom.Dto.Category;
import com.example.ecom.Dto.Product;
import com.example.ecom.Serive.CategoryService;
import com.example.ecom.Serive.ProductSerivce;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {


	
	@GetMapping("/")
	public String home()
	{
		return "admin/home";
	}
	
	
	@GetMapping("/loadProduct")
	public String product(Model m)
	{
		List<Category> categories=categoryService.getAllCategory();
		m.addAttribute("categories", categories);
		return "admin/add_product";
	}
	
	/*
	 * ALL Display Category 
	 */
	@GetMapping("/category")
	public String cate(Model m)
	{
		m.addAttribute("categories", categoryService.getAllCategory());
		return "admin/category";
	}
	
	@Autowired
	private ProductSerivce productSerivce;
	
	@Autowired
	private CategoryService categoryService;
	
	/*
	 * Insert the method...
	 */
	@PostMapping("/insertCatetgory")
	public String createCategory(@ModelAttribute Category category,
			@RequestParam("file")MultipartFile file ,HttpSession session)
	{
		String imageName=file!=null ? file.getOriginalFilename() : "default.jpg";
		category.setImgageName(imageName);
		Boolean f=categoryService.checkByName(category.getName());
		if(f)
		{
			session.setAttribute("msg","CategoryName is Already save !!");
		}else
		{
			Category category2=categoryService.saveCategory(category);
			if(ObjectUtils.isEmpty(category2))
			{
				session.setAttribute("error", "Not saved ! internal server error");
			}
			else
			{
				session.setAttribute("succMsg", "Save SuccessFully !!");
			}
		}
			return "redirect:/admin/category";
	}
	
	/*
	 * Delete Category...
	 */
	@GetMapping("/deleteCategory/{id}")
	public String deleteCategory(@PathVariable int id,HttpSession session)
	{
		Boolean f=categoryService.deleteCategory(id);
		if(f)
		{
			session.setAttribute("msg","Delete Delete Success");
		}
		else
		{
			session.setAttribute("error", "Something wrong on server");
		}
		return "redirect:/admin/category";
	}
	
	/*
	 * EditCategory...
	 */
	@GetMapping("/loadEditCategory/{id}")
	public String editCategory(@PathVariable int id,Model m)
	{
		m.addAttribute("category", categoryService.getByCategoryId(id));
		return "admin/edit_category";
	}
	
	/*
	 * Update the Category....
	 */
	@PostMapping("/updateCategory")
	public String UpdateCategory(@ModelAttribute Category category,@RequestParam("file")MultipartFile file,
			HttpSession session)
	{
		Category oldcategory=categoryService.getByCategoryId(category.getId());
		String imageName=file.isEmpty() ? oldcategory.getImgageName(): file.getOriginalFilename();
		
		
		if(!ObjectUtils.isEmpty(category))
		{
			oldcategory.setName(category.getName());
			oldcategory.setIsActive(category.getIsActive());
			oldcategory.setImgageName(imageName);
		}
		Category updateCategory=categoryService.saveCategory(oldcategory);
		if(!ObjectUtils.isEmpty(updateCategory))
		{
			session.setAttribute("msg", "Category update Success !!");
		}
		return "redirect:/admin/loadEditCategory/"+category.getId();
	}
	
	/*
	 * Product Insert...
	 */
	@PostMapping("/saveProduct")
	public String insertSave(@ModelAttribute Product product,HttpSession session,
			@RequestParam ("file")MultipartFile file)
	{

		String imageName=file.isEmpty() ? "default.jpg":file.getOriginalFilename();
		product.setImage(imageName);
		product.setDiscount(0);
		product.setDiscountPrice(product.getPrice());
		Boolean f=productSerivce.checkBytitle(product.getTitle());
		if(f)
		{
			session.setAttribute("msg", "Product is Already Save !!");
		}else
		{
			Product p=productSerivce.saveProduct(product);
			if(!ObjectUtils.isEmpty(p))
			{
				session.setAttribute("msg","Register is SuccessFully !!");
			}
			else
			{
				session.setAttribute("error","Something is Wrong !!");
			}
		}
		return "redirect:/admin/loadProduct";
	}
	
	/*
	 * product view Details...
	 */
	@GetMapping("/loadviewProduct")
	public String veiwProduct(Model m)
	{
		m.addAttribute("products",productSerivce.getAllProduct());
		return "admin/adminproduct";
	}
	
	/*
	 * Delete the Product...
	 */
	@GetMapping("/deleteProduct/{id}")
	public String deleteProduct(@PathVariable int id,HttpSession session)
	{
		Boolean f=productSerivce.deleteProduct(id);
		if(f)
		{
			session.setAttribute("msg", "Delete is Product");
		}else
		{
			session.setAttribute("error","Something is wrong");
		}
		return "admin/adminproduct";
	}
	
	/*
	 * EditLoadProduct...
	 */
	@GetMapping("/editProduct/{id}")
	public String editProduct(@PathVariable int id,Model m)
	{
		m.addAttribute("products", productSerivce.getByIdProduct(id));
		m.addAttribute("categories",categoryService.getByCategoryId(id));
		return"admin/edit_Product";
	}
	
	/*
	 * Update Product...
	 */
	@PostMapping("/updateProdduct")
	public String updateProduct(@ModelAttribute Product product,@RequestParam("file") MultipartFile file,
			HttpSession session)
	{
		if(product.getDiscount()< 0 || product.getDiscount()>100)
		{
			session.setAttribute("error","Invalid Discount");
		}
		else
		{
		Product pr=productSerivce.updateProduct(product, file);
		if(!ObjectUtils.isEmpty(pr))
		{
			session.setAttribute("msg","Product Update success !!");
		}else
		{
			session.setAttribute("error","Something is wrong");
		}
	}
		return "redirect:/admin/editProduct/"+product.getId();
	}
	
	//Search RestApi ...
		@GetMapping("/search-order")
		public String searchProduct(@RequestParam String rderId, Model m)
		{
			return"/admin/oredrs";
		}
}









