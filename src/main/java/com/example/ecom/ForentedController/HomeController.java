package com.example.ecom.ForentedController;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ecom.Dto.Category;
import com.example.ecom.Dto.Product;
import com.example.ecom.Dto.User;
import com.example.ecom.Serive.CategoryService;
import com.example.ecom.Serive.ProductSerivce;
import com.example.ecom.Serive.UserService;
import com.example.ecom.util.CommomUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
	private CategoryService categoryService;
	
	@Autowired
	private ProductSerivce productSerivce;
	
	@GetMapping("/")
	public String base()
	{
		return "base";
	}
	
	@GetMapping("/nav")
	public String nav()
	{
		return "nav";
	}
	
	@GetMapping("/index")
	public String index()
	{
		return "index";
	}
	
	@GetMapping("/signin")
	public String login()
	{
		return "login";
	}
	
	@GetMapping("/register")
	public String register()
	{
		return "register";
	}
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/saveRegister")
	public String insertRegister(@ModelAttribute User user,HttpSession session)
	{
		
		User u=userService.getUserByEmail(user.getEmail());
		if(u!=null)
		{
			session.setAttribute("msg","Email is Already saved");
			
		}else
		{
			User u1=userService.insertUser(user);
			if(!ObjectUtils.isEmpty(u1))
			{
				session.setAttribute("msg", "Register is SuccessFuuly !!");
			}else
			{
				session.setAttribute("error", "Something is wrong !!");
			}
		}
		return "redirect:/register";
	}
	
	@GetMapping("/products")
	public String product(Model m,@RequestParam(value ="category" , defaultValue ="")String category)
	{
		List<Category> categories=categoryService.getAllActiveCategory();
		List<Product> products=productSerivce.getAllProductActiveProduct(category);
		m.addAttribute("categories", categories);
		m.addAttribute("products", products);
		return "product";
	}
	
	@GetMapping("/product/{id}")
	public String pro(@PathVariable int id,Model m)
	{
		Product productById=productSerivce.getByIdProduct(id);
		m.addAttribute("p", productById);
		return "view_Detail";
	}
	
	//Forget Password code
	@GetMapping("/forget-password")
	public String showForgetPassword()
	{
		return "forget_password";
	}
	
	@PostMapping("/forgot-password")
	public String processForgetPassword(@RequestParam String email,HttpSession session,
			HttpServletRequest request)
	{
		User u=userService.getUserByEmail(email);
		if(ObjectUtils.isEmpty(u))
		{
			session.setAttribute("error","invalid Email");
		}else
		{
			String resetToken=UUID.randomUUID().toString();
			userService.updateUserResetToken(email,resetToken);
			//Generate URL:httphost:8080/reset-password?Token=kjgkjhkjjhiuhi
			
			String url=CommomUtil.generateUrl(request)+"/reset-password?token"+resetToken;
			//Boolean sendMail=CommomUtil.sendMail();
			//if(sendMail)
			//{//
			//	session.setAttribute("msg","Plase check your email..Password Reset link sent");
			//}else
			//{
			//	session.setAttribute("error", "Something wrong on server ! email not send");
			//}
		}
		return "redirect:/forget-password";
	}
	
	//Reset Password code 
	@GetMapping("/reset-password")
	public String resetPassword()
	{
		return "reset_password";
	}
	
	//Search RestApi ...
	@GetMapping("/search")
	public String searchProduct(@RequestParam String ch, Model m)
	{
		List<Product> searchProducts=productSerivce.searchProduct(ch);
		m.addAttribute("products", searchProducts);
		List<Category> categories=categoryService.getAllActiveCategory();
		m.addAttribute("categories", categories);
		return"product";
	}
}




