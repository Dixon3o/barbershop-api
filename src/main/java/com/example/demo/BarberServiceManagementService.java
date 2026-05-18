package com.example.demo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class BarberServiceManagementService {
	
	@Autowired
	private BarberServiceRepository barberServiceRepository;
	@Autowired 
	private UserRepository userRepository;
	
	public List<BarberService> getAll(){
		return barberServiceRepository.findAll();
	}
	
	public BarberService create(BarberService b) {
		return barberServiceRepository.save(b);
	}
	
	
	public void delete(BarberServiceId id) {
		BarberService existingBarberService = barberServiceRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Ne postoji!"));
		
		if(existingBarberService == null) {
			throw new RuntimeException("Nema tog naloga");
		}
		String email = SecurityContextHolder.getContext()
				   .getAuthentication()
				   .getName();

		User loggedIn = userRepository.findByEmail(email).orElseThrow();
		
		if(!loggedIn.getId().equals(existingBarberService.getBarber().getUser().getId())) {
			
			throw new RuntimeException("Nije tvoj nalog");
			
		}
		
		barberServiceRepository.deleteById(id);
	}
	public BarberService updateBarberServiceById(BarberService s) {
		
		BarberService existingBarberService = barberServiceRepository.findById(s.getId()).orElse(null);
		if (existingBarberService == null) {
		       return null; 
		}
		
		String email = SecurityContextHolder.getContext()
				   .getAuthentication()
				   .getName();

		User loggedIn = userRepository.findByEmail(email).orElseThrow();
		
		if(!loggedIn.getId().equals(s.getBarber().getUser().getId())) {
			 throw new RuntimeException("Nije tvoj nalog");
		}
		
		existingBarberService.setCena_override(s.getCena_override());
		return barberServiceRepository.save(existingBarberService);
	}

}
