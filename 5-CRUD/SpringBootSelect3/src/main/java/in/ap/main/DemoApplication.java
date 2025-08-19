package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.beans.User;
import in.ap.main.dao.UserDao;

@SpringBootApplication
public class DemoApplication implements CommandLineRunner {

    @Autowired
    private UserDao userDao;  // Inject the DAO

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
    	
        User user3 = userDao.getUserByEmail("aman@gmail.com");
        System.out.println("--------------------------------------");
        System.out.println("Name :"+ user3.getName());
        System.out.println("Email :"+ user3.getEmail());
        System.out.println("Gender :"+ user3.getGender());
        System.out.println("City :"+ user3.getCity());
        System.out.println("--------------------------------------");
        
        User user4 = userDao.getUserByEmail("ram@gmail.com");
        System.out.println("Name :"+ user4.getName());
        System.out.println("Email :"+ user4.getEmail());
        System.out.println("Gender :"+ user4.getGender());
        System.out.println("City :"+ user4.getCity());
        System.out.println("--------------------------------------");
        
        User user1 = userDao.getUserByEmail("sita@gmail.com");
        System.out.println("Name :"+ user1.getName());
        System.out.println("Email :"+ user1.getEmail());
        System.out.println("Gender :"+ user1.getGender());
        System.out.println("City :"+ user1.getCity());
        System.out.println("--------------------------------------");
        
        User user2 = userDao.getUserByEmail("karan@gmail.com");
        System.out.println("Name :"+ user2.getName());
        System.out.println("Email :"+ user2.getEmail());
        System.out.println("Gender :"+ user2.getGender());
        System.out.println("City :"+ user2.getCity());
        System.out.println("--------------------------------------");
        
        User user5 = userDao.getUserByEmail("tina@gmail.com");
        System.out.println("Name :"+ user5.getName());
        System.out.println("Email :"+ user5.getEmail());
        System.out.println("Gender :"+ user5.getGender());
        System.out.println("City :"+ user5.getCity());
        System.out.println("--------------------------------------");
     
    }
}

