package in.ap.main.controllers;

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
	public String openReg(Model model)
	{
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/regForm")
	public String openRegForm(@ModelAttribute("user") User user , Model model)
	{
		boolean status = userService.getUserDetails(user);
		if(status) 
		{
			model.addAttribute("successMsg", "User register successfully");
		}
		else
		{
			model.addAttribute("errorMsg", "User not register successfully sue to some error!");
		}
		return "register";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage(Model model)
	{
		model.addAttribute("user", new User());
		return "login";
	}
	
	@PostMapping("/loginForm")
	public String openProfilePage(@ModelAttribute("user")User user, Model model)
	{
	(validUser != null)
		{
			model.addAttribute("modelName", validUser.getName());
			return "profile";
		}
		else
		{
			model.addAttribute("errorMsg", "Please try again!");
			return "login";
		}
			User validUser = userService.loginUser(user.getEmail(), user.getPassword());
		if
		
	}
	@GetMapping("/logout")
	public String logout(HttpServletRequest req )
	{
		
		HttpSession s = req.getSession(false);
		if(s != null) 
		{
			s.invalidate();
		}
		
		return "login";
	}
}
