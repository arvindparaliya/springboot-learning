package in.ap.main.service;


import java.util.List;

import in.ap.main.entities.Student;

public interface StudentService {
	
	public boolean addStudentDetails(Student std);
	
	public List<Student> getAllStdDetails();
	public Student getStdDetails(long id);
	
	public boolean updateStdDetails(long id, float marks);
	
	public boolean deleteStdDetails(long id);
	
}
