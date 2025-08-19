package in.ap.main.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ap.main.entities.Student;
import in.ap.main.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public boolean addStudentDetails(Student std) {
		
		boolean status = false;
		try {
			studentRepository.save(std);
			status = true;
			
		}catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
		
	}

	@Override
	public List<Student> getAllStdDetails() {
		
		return studentRepository.findAll();
	}

	@Override
	public Student getStdDetails(long id) {
	    Optional<Student> optional = studentRepository.findById(id);
	    if (optional.isPresent()) {
	        return optional.get(); // return the found Student!
	    }
	    return null; // if not found, return null
	}

	@Override
	public boolean updateStdDetails(long id, float marks) {
		Student std = getStdDetails(id);
		if(std != null) {
			std.setMarks(marks);
			studentRepository.save(std);
			
			return true;
		}
		return false;
	}

	@Override
	public boolean deleteStdDetails(long id) {
		boolean status = false;
		
		try {
			studentRepository.deleteById(id);
			status = true;
			
		}catch (Exception e) {
			e.printStackTrace();
			status = false;
		}
		return status;
	}

}
