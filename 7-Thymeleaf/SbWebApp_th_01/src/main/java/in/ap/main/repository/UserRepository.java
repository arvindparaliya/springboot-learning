package in.ap.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ap.main.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{
	User findByEmail(String email);
}
