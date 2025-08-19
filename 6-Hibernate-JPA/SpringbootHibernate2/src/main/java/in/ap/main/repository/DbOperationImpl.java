package in.ap.main.repository;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import in.ap.main.config.HibernateConfig;
import in.ap.main.entities.User;

@Repository
public class DbOperationImpl implements DbOperations {

	@Override
	public User getUserDetails(Long id) {
		User user = null;
		
		try(
			Session session = HibernateConfig.getSessionFactory().openSession();
				)
		{
			user = session.get(User.class, id);

		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return user;
	}

}
