package in.ap.main;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

import in.ap.main.dao.UserDao;
import in.ap.main.entity.Student;

@SpringBootApplication
public class SpringbootCrud01Application implements CommandLineRunner
{	
	@Autowired
	private UserDao userDao;

	public static void main(String[] args) 
	{
		SpringApplication.run(SpringbootCrud01Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		//Scanner sc = new Scanner(System.in);
		
		//Student std1 = new Student(sc.next(), sc.next(), sc.next(), sc.next());
		Student std1 = new Student("Ram", "ram@gmail.com", "Male", "Ayodhya");
		boolean status = userDao.insertValue(std1);
		
		if(status)
		{
			System.out.println("Insertion successfull! :)");
		}
		else
		{
			System.out.println("Failed! :(");
		}
	}

}
