package in.ap.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@SpringBootApplication
@RestController
public class SpringBootProject01Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProject01Application.class, args);
	}
	
	@GetMapping("/")
	public String printHello() {
		
		return "<h3 style='color:Blue'>Hey Durgesh !</h3?";
	}

}
