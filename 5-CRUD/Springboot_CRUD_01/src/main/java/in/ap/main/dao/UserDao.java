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
	
	public boolean insertValue(Student std)
	{	
		boolean status = false;
		
		try {
			String insert_sql_query = "INSERT INTO student(name, email, gender, city) VALUES(?, ?, ?, ?)";
			int count =jdbcTemplate.update(insert_sql_query, std.getName(), std.getEmail(), std.getGender(), std.getCity());
			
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
			status = false;
			e.printStackTrace();
		}
		return status;
	}
}
