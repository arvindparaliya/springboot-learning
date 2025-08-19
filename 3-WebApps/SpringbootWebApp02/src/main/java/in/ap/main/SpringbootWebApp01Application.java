package in.ap.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication    //for component-scan we have to crate all sub-folder of this
public class SpringbootWebApp01Application {

	public static void main(String[] args) 
	{
		SpringApplication.run(SpringbootWebApp01Application.class, args);	
	}

}
