package com.example.demo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service

public class UserService {
	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JwtUtil jwtUtil;
	
	@Autowired
	private UserRepository userRepository;
	
	public List<User> getAll(){	
		return userRepository.findAll();
	}
	
	public User create(User app) {
		return userRepository.save(app);
	}
	
	public void delete(Long Id) {
		
		User existingUser = userRepository.findById(Id).orElse(null);
		
		if(existingUser == null) {
			throw new RuntimeException("Nema tog naloga");
		}
		
		String email = SecurityContextHolder.getContext()
				   .getAuthentication()
				   .getName();

		User loggedIn = userRepository.findByEmail(email).orElseThrow();
		
		if(loggedIn.getId().equals(existingUser.getId()) && existingUser.getRole().equals("BARBER")) {
		    throw new RuntimeException("Ne možeš obrisati svoj BARBER nalog!");
		}
		
		if(existingUser.getRole().equals("CLIENT")) {
			if(!loggedIn.getId().equals(existingUser.getId())) {
				  throw new RuntimeException("Nije tvoj nalog");
			  }
		}
	
		
		userRepository.deleteById(Id);
	}
	
	public void register(User user) {
		
		if(userRepository.findByEmail(user.getEmail()).isPresent()) {
		    throw new RuntimeException("Vec postoji nalog sa ovim emailom!");
		}
		
		String hashedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(hashedPassword);
		user.setRole("CLIENT");
		userRepository.save(user);
		
	}
	
	public String login(String email, String password) {
	
		authenticationManager.authenticate(
			    new UsernamePasswordAuthenticationToken(email, password)
		);
		
		return jwtUtil.generateToken(email);
		
	}
	
	public User updateUserById(User user) {
		
		 User existingUser = userRepository.findById(user.getId()).orElse(null);
		 if (existingUser == null) {
		          return null; 
		 }
	
		   
		 String email = SecurityContextHolder.getContext()
			   .getAuthentication()
			   .getName();

		 User loggedIn = userRepository.findByEmail(email).orElseThrow();
		   
		 if(!loggedIn.getId().equals(user.getId())) {
			 throw new RuntimeException("Nije tvoj nalog");
		 }
		   
		 existingUser.setEmail(user.getEmail());
		 existingUser.setIme(user.getIme());
		 existingUser.setPrezime(user.getPrezime());
		 existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
		 existingUser.setRole(user.getRole());
		 
		 return userRepository.save(existingUser);
	}

}
