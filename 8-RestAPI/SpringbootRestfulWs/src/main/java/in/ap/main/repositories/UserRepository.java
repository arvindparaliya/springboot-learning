package in.ap.main.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ap.main.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	
	
}
