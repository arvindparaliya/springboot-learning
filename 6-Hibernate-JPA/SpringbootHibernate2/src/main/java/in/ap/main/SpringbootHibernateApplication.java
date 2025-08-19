package in.ap.main;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import in.ap.main.entities.User;
import in.ap.main.repository.DbOperations;



@SpringBootApplication
public class SpringbootHibernateApplication {

	public static void main(String[] args) {
		
		ApplicationContext con= SpringApplication.run(SpringbootHibernateApplication.class, args);
		DbOperations dbop =con.getBean(DbOperations.class);
		
		dbop.getUserDetails(1L);
		User user = dbop.getUserDetails(1L);
		if(user != null) {
			System.out.println(user.getName());
			System.out.println(user.getEmail());
		}
		else {
			System.out.println("USER NOT FOUND!");
		}
		
		
	}
	

}
