package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.dao.UserDao;
import in.ap.main.entity.User;

@SpringBootApplication
public class SpringbootCrudApplication implements CommandLineRunner {
	
	@Autowired
	private UserDao userDao;
	
	public static void main(String[] args) {
		SpringApplication.run(SpringbootCrudApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
//		User user1 = new User("deepak", "deepak@gmail.com", "male", "delhi");
//			boolean status = userDao.insertUser(user1);
//			
//			if (status) {
//				System.out.println("User insert successfully!!");
//			}
//			else {
//				System.out.println("Failed Due to some error.");
//			}
		
		
//		User user = new User("deepak", "deepak@gmail.com", "male", "Chandigrah");
//		boolean status = userDao.updateUser(user);
//		
//		if(status) {
//			System.out.println("Updation successful!");
//		}else {
//			System.out.println("failed!");
//		}
	
//		boolean status = userDao.deleteUserByEmail("deepak@gmail.com");
//		if (status) {
//			System.out.println("Delete succesfully!");
//		}else {
//			System.out.println("Failed");
//		}
		
		  	User user3 = userDao.getUserByEmail("aman@gmail.com");
		    System.out.println("=====================================");
	        System.out.println("Name :"+ user3.getName());
	        System.out.println("Email :"+ user3.getEmail());
	        System.out.println("Gender :"+ user3.getGender());
	        System.out.println("City :"+ user3.getCity());
	        System.out.println("=====================================");
	        
	        User user4 = userDao.getUserByEmail("ram@gmail.com");
	        System.out.println("=====================================");
	        System.out.println("Name :"+ user4.getName());
	        System.out.println("Email :"+ user4.getEmail());
	        System.out.println("Gender :"+ user4.getGender());
	        System.out.println("City :"+ user4.getCity());
	        System.out.println("=====================================");
	     
		
	}
	
}
