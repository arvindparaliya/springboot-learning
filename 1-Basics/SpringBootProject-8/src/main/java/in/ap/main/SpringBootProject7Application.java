package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.dao.UserDao;
import in.ap.main.entity.User;

@SpringBootApplication
public class SpringBootProject7Application implements CommandLineRunner {
	
	@Autowired
	private UserDao userDao;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootProject7Application.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		
		User user1 = new User("Ram", "ram@gmail.com", "Male", "Ayodhya");
		boolean status = userDao.insertUser(user1);
		
		if(status) {
			System.out.println("User insert Successfully!!");
		}
		else {
			System.out.println("Failed");
		}
	}
	
}
