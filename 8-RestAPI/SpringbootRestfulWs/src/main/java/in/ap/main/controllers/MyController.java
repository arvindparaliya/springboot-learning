package in.ap.main.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import in.ap.main.entities.User;
import in.ap.main.repositories.UserRepository;
import in.ap.main.services.UserService;

@RestController
public class MyController {

	private final UserRepository userRepository;

	@Autowired
	private UserService userService;

	MyController(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@PostMapping("/user")
	public User addUserDetails(@RequestBody User user) {

		return userService.createUser(user);
	}

	@GetMapping("/user")
	public List<User> getAllUser() {

		return userService.getAllUsers();
	}

	@GetMapping("/user/{id}")
	public ResponseEntity<User> getUserById(@PathVariable int id) {

		User user = userService.getUserById(id).orElse(null);
		if (user != null) {
			return ResponseEntity.ok().body(user);
		} else {
			return ResponseEntity.notFound().build();
		}

	}

	@PutMapping("/user/{id}")
	public ResponseEntity<User> updateUserDetails(@PathVariable int id, @RequestBody User user) {

		User updatedUser = userService.updateUserDetails(id, user);
		if (updatedUser != null) {
			return ResponseEntity.ok(updatedUser);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	@DeleteMapping("/user/{id}")
	public ResponseEntity<User> deleteUser(@PathVariable int id) {
		
		userService.deleteUser(id);
		return ResponseEntity.noContent().build();
		
	}
}
