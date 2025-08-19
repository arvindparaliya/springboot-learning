package in.ap.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication

//it's combination of three annotations :
//1. @Configuration 2. @ComponentScane 3. @EnableAutoConfiguration
public class SpringbootStandAlone01Application 
{
	public static void main(String[] args) 
	{
		
		System.out.println("Stand Alone application started...");
		
		SpringApplication.run(SpringbootStandAlone01Application.class, args);
		
		System.out.println("Stand Alone application Finished...");
	}

}
