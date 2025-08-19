package in.ap.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.ap.main.beans.Student;

@SpringBootApplication
public class SpringbootLecture072Application implements CommandLineRunner
{

	public static void main(String[] args) 
	{
		SpringApplication.run(SpringbootLecture072Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception 
	{
		std().displayStdDetails();
		System.out.println("=====================");
		std2().displayStdDetails();
	}
	
	@Bean
	public Student std()
	{
		return new Student("Amit", 101, 99.2f);
	}
	@Bean
	public Student std2()
	{
		return new Student("Amit", 101, 99.2f);
	}

}
