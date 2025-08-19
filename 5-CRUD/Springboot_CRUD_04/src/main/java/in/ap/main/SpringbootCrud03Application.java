package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.dao.UserDao;
import in.ap.main.entity.Student;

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
		
		Student std1 = new Student();
		
		boolean status = userDao.selectStudent(std1);
		
		if(status)
		{
			System.out.println("Name :" + std1.getName());
			System.out.println("Email :" + std1.getEmail());
			System.out.println("Gender :" + std1.getGender());
			System.out.println("City :" + std1.getCity());
			System.out.println("==========================");
		}
		else
		{
			System.out.println("Failed ! : (");
		}
	}

}
