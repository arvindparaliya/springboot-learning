package in.ap.main.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ap.main.entities.User;
import in.ap.main.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService
{	
	@Autowired
	private UserRepository userRepository;

	@Override
	public boolean registerUser(User user) 
	{
		try
		{
			userRepository.save(user);
			return true;
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
			return false;
		}
	}

}

