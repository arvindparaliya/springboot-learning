package in.ap.main.services;

import in.ap.main.entities.User;

public interface UserService
{
	public boolean getUserDetails(User user);
	
	public User loginUser(String email, String password);
		
}
