package in.ap.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import in.ap.main.entity.Student;

@Repository
public class UserDao 
{

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public boolean updateCityByEmail(String city, String email) 
	{
		boolean status = false;

		try 
		{
			String update_sql_query = "UPDATE student SET city = ? WHERE email = ?";
			int count = jdbcTemplate.update(update_sql_query, city, email);

			if (count > 0) 
			{
				status = true;
			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}

		return status;
	}

	
	public boolean UpdateStudent(Student std)
	{
		boolean status = false;
		
		try 
		{	
			String update_sql_query = "UPDATE student SET name=?, gender=?, city=? WHERE email=?";
			int count =jdbcTemplate.update(update_sql_query, std.getName(), std.getGender(), std.getCity(), std.getEmail());
			
			if(count >0)
			{
				status = true;
			}
			else
			{
				status = false;
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return status;
	}
	
}
