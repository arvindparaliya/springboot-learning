package in.ap.main;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.ap.main.entities.User;



@SpringBootApplication
public class SpringbootHibernateApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootHibernateApplication.class, args);
		
		Configuration cfg = new Configuration();
		cfg.configure("/in/ap/main/config/hibernate.cfg.xml");
		
		SessionFactory sessionFactory = cfg.buildSessionFactory();
		Session session = sessionFactory.openSession();
		//Transaction transaction = session.beginTransaction(); //don't need for get the values from database
		
		try {
			User user = session.get(User.class, 4L);
			
			if(user != null) {
				System.out.println(user.getName());
				System.out.println(user.getEmail());
				
			}else {
				System.out.println("User Not Found!");
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
	

}
