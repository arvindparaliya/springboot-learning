package in.ap.main.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.ap.main.beans.Student;

@Configuration
public class AppConfig {
	
	@Bean
	public CommandLineRunner cmd() {
	
		return new CommandLineRunner() {
			
			@Override
			public void run(String... args) throws Exception {
				stdData1().display();
				System.out.println("-------------->");
				stdData2().display();
				
			}
		};
	}
	
	
	@Bean
	public Student stdData1() {
		
		return new Student("Bhautik", 101, 92.3f);
	}
	@Bean
	public Student stdData2() {
		
		return new Student("Rajesh", 102, 66.9f);
	}
}
