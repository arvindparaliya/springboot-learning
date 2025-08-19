package in.ap.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@Controller   //we have to use "@ResponseBody" Because we don't have any body
@RestController //when we use it at that time we don't need to use @ResponseBody annotation
public class MyController 
{	
	@GetMapping("/")
	//@ResponseBody // use with @Controller for direct view and just provide body of direct output
	public String handlerMethod()
	{
		//return "<h2 style='color:Orange'>Hello Ram!</h2>";
		return "<h2 style='color:red'>Rest Controller Worked! </h2>";
	}
}
