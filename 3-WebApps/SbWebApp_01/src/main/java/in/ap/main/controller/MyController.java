package in.ap.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.ap.main.entities.User;
import in.ap.main.services.UserService;

@Controller
public class MyController 
{	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String openContact()
	{	
		return "contact-us";
	}
	
	
	@GetMapping("/regPage")
	public String openRegPage(Model model)
	{	
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("/regForm")
	public String submitRegFor(@ModelAttribute("user") User user)
	{
		return "";
	}
	
}
