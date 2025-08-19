package in.ap.main;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import in.ap.main.beans.Student;

@SpringBootApplication
public class SpringBootProject5Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProject5Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		stdData1().display();
		System.out.println("-------------------------->");
		stdData2().display();
		
	}
	
	@Bean
	public Student stdData1() {
		
		return new Student("Raju",101, 99.2f);
	}
	@Bean
	public Student stdData2() {
		
		return new Student("Bheem",102, 91.2f);
	}

}
