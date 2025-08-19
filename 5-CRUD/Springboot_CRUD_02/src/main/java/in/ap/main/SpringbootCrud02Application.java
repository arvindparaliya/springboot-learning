package in.ap.main;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.dao.UserDao;
import in.ap.main.entity.Student;

@SpringBootApplication
public class SpringbootCrud02Application implements CommandLineRunner
{	
	@Autowired
	private UserDao userDao;
	
	public static void main(String[] args) 
	{
		SpringApplication.run(SpringbootCrud02Application.class, args);
	}

//	@Override
//	public void run(String... args) throws Exception 
//	{
//		Student std1 = new Student("arv", "arv@gmail.com", "Male", "Jivapar");
//		boolean status =userDao.UpdateStudent(std1);
//		
//		if(status)
//		{
//			System.out.println("student is Updated!");
//		}
//		else
//		{
//			System.out.println("Failed! :(");
//		}
//	}
	
	@Override
	public void run(String... args) throws Exception 
	{
	    boolean status = userDao.updateCityByEmail("NewCity", "arv@gmail.com");

	    if (status) 
	    {
	        System.out.println("Student updated successfully!");
	    } 
	    else 
	    {
	        System.out.println("Update failed!");
	    }
	}
}
	

