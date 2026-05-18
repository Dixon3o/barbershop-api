package com.example.demo;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
	
	
	@Autowired
	private UserService userService;
	
	@PreAuthorize("hasRole('BARBER')")
	@GetMapping
	public List<User> getAll(){
		return userService.getAll();
		
	}
	
	@PreAuthorize("hasRole('BARBER') or hasRole('CLIENT')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long Id) {
		userService.delete(Id);
	}
	
	@PostMapping("/register")
	public void Register(@Valid @RequestBody User app) {
		userService.register(app);
	}
	
	@PostMapping("/login")
	public String login(@RequestBody LoginRequest request) {
		return userService.login(request.getEmail(), request.getPassword());
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PutMapping("/update/{id}")
	 public ResponseEntity<User> updateAppointmentById(@RequestBody User user) {
		
	  User result = userService.updateUserById(user);
	  
	  if(result == null) {
	   return ResponseEntity.notFound().build();
	  }
	  return ResponseEntity.ok(result);
	 }
	

}
