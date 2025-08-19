package in.ap.main.dao;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import in.ap.main.entity.Student;


@Repository
public class UserDao {

    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Student getUserByEmail(String email) {
        String SELECT_SQL_QUERY = "SELECT * FROM users WHERE email = ?";
        return jdbcTemplate.queryForObject(SELECT_SQL_QUERY, new UserRowMapper(), email);
    }

    public static final class UserRowMapper implements RowMapper<Student> {
        @Override
        public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        	
            Student std = new Student();
            std.setName(rs.getString("name"));
            std.setEmail(rs.getString("email"));
            std.setGender(rs.getString("gender"));
            std.setCity(rs.getString("city"));
            
            return std;
        }
    }
}
