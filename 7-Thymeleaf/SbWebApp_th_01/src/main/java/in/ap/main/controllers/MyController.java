package in.ap.main.controllers;

import java.net.http.HttpRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ap.main.entities.User;
import in.ap.main.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class MyController 
{
	@Autowired
	private UserService userService;
	
	@GetMapping("/regPage")
	private String openRegPage(Model model)
	{
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/regForm")
	private String regPage(@ModelAttribute("user") User user, Model model)
	{
		boolean status = userService.getUserDetails(user);
		
		if(status)
		{
			model.addAttribute("successMsg", "User Registered successfully!");
			return "login";
		}
		else
		{
			model.addAttribute("errorMsg", "Ops! Please try again!");
			return "register";
		}
			
	}
	@GetMapping("/loginPage")
	private String openLogForm(Model model)
	{
		model.addAttribute("user", new User());
		return "login";
	}
	@PostMapping("/loginForm")
	private String userLoginP(@ModelAttribute("user") User user, Model model)
	{
		User validUser = userService.loginUser(user.getEmail(), user.getPassword());
		if(validUser != null)
		{
			return "profile";
		}
		else
		{
			return "login";
		}
	}
	@GetMapping("/logoutPage")
	public String logout(HttpServletRequest reqest )
	{
		
		HttpSession s = reqest.getSession(false);
		if(s != null) 
		{
			s.invalidate();
		}
		return "redirect:/loginPage";
	}
}
