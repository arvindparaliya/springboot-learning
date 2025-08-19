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
public class MyController {
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/regPage")
	public String openRegPage(Model model) {
		
		model.addAttribute("user", new User());
		return "register";
	}
	
	@PostMapping("regForm")
	public String submitForm(@ModelAttribute("user") User user, Model model) {
		
		boolean status = userService.registerUser(user);
		try {
			if(status) {
				model.addAttribute("successMsg", "User register successfully!");
			}
			else {
				model.addAttribute("errorMsg", "Try again!");
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		return "register";
	}
	@GetMapping("/loginPage")
	public String openLoginPage(Model model) {
		
		model.addAttribute("user", new User());
		return "login";
		
	}
	
	@PostMapping("/loginForm")
	public String submitLoginForm(@ModelAttribute("user") User user, Model model) {
		
		User validUser = userService.loginUser(user.getEmail(), user.getPassword());
		
		if(validUser != null) {
			
			model.addAttribute("modelName", validUser.getName());
			return "profile";
		}else {
			
			model.addAttribute("errorMsg", "Opps! email and password didn't match!");
			return "login";
		}

	}
	@GetMapping("/logout")
	public String logoutUser(HttpServletRequest request) {
		
		HttpSession session = request.getSession(false);
		if(session !=null) {
			
			session.invalidate();
		}
		return "login";
	}
}
