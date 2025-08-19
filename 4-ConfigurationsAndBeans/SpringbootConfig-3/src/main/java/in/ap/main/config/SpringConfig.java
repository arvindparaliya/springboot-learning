package in.ap.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.ap.main.beans.Student;

@Configuration
public class SpringConfig implements CommandLineRunner
{

	@Override
	public void run(String... args) throws Exception
	{	
		System.out.println("------------------");
		std().display();
		System.out.println("=====================");
		std2().display();
	}
	
	@Bean
	public Student std()
	{
		return new Student("Bhautik", 101, 99.9f);
	}
	
	@Bean
	public Student std2()
	{
		return new Student("Hardik", 102, 93.9f);
	}

}
