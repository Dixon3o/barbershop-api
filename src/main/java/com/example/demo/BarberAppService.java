package com.example.demo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service

public class BarberAppService {
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private BarberRepository barberRepository;
	@Autowired
	private UserRepository userRepository;
	
	
	public List<Barber> getAll(){
		return barberRepository.findAll();
	}
	
	public Barber create(Barber app) {
		return barberRepository.save(app);
	}
	
	public void delete (Long Id) {
		barberRepository.deleteById(Id);
	}
	
	public Barber createWithUser(Barber barber, User user) {
		if(userRepository.findByEmail(user.getEmail()).isPresent()) {
		    throw new RuntimeException("Vec postoji nalog sa ovim emailom!");
		}
		String hashedPassword = passwordEncoder.encode(user.getPassword());
		user.setPassword(hashedPassword);
		user.setRole("BARBER");
		userRepository.save(user);
		barber.setUser(user);
		barberRepository.save(barber);
		return barber;
		
	}
	
	public Barber updateBarberById(Barber b) {
		Barber existingBarber = barberRepository.findById(b.getUser().getId()).orElse(null);
		if (existingBarber == null) {
			return null; 
		}
		String email = SecurityContextHolder.getContext()
				.getAuthentication()
				.getName();

		User loggedIn = userRepository.findByEmail(email).orElseThrow();
		if(!loggedIn.getId().equals(b.getUser().getId())) {
			throw new RuntimeException("Nije tvoj nalog");
		}
		existingBarber.setOpis(b.getOpis());
		existingBarber.setSlika_url(b.getSlika_url());
		existingBarber.setUser(b.getUser());
		return barberRepository.save(existingBarber);
	}
	
}
