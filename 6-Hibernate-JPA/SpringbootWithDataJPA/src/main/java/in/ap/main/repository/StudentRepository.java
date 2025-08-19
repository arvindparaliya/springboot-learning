package in.ap.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ap.main.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	
}
