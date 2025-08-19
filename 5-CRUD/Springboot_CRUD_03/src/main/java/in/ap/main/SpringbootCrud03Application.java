package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.dao.UserDao;

@SpringBootApplication
public class SpringbootCrud03Application implements CommandLineRunner
{
	@Autowired
	private UserDao userDao;
	
	public static void main(String[] args)
	{
		SpringApplication.run(SpringbootCrud03Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		boolean status = userDao.deleteStudent("raju@gmail.com");
		
		if(status)
		{
			System.out.println("Student deleted successfully!");
		}
		else
		{
			System.out.println("Failed ! : (");
		}
	}

}
