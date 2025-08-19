package in.ap.main.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao 
{	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public boolean deleteStudent(String email)
	{
		boolean status = false;
		try
		{	
			String delete_sql_query = "DELETE FROM student WHERE email = ?";
			int count = jdbcTemplate.update(delete_sql_query, email);
			
			if(count > 0)
			{
				status = true;
			}
		}
		catch(Exception e)
		{	
			status = false;
			e.printStackTrace();
		}
		return status;
		
	}
}
