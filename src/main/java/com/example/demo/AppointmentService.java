package com.example.demo;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service


public class AppointmentService {
	
	@Autowired
	private BarberServiceRepository barberServiceRepository;
	@Autowired
	private ServiceRepository serviceRepository;
	@Autowired
	private AppointmentRepository appointmentRepository;
	@Autowired
	private UserRepository userRepository;

	public List<Appointment> getAll(){
		return appointmentRepository.findAll();
	}
	
	public List<Appointment> getByUserId(Long clientId){
		String email = SecurityContextHolder.getContext()
			    .getAuthentication()
			    .getName();

		User loggedIn = userRepository.findByEmail(email).orElseThrow();
		if(!loggedIn.getId().equals(clientId)) {
			throw new RuntimeException("Nije tvoj nalog!");
		}
		return appointmentRepository.findByUserId(clientId);
	}
	
	public List<Appointment> getByBarberId(Long barberId){
		return appointmentRepository.findByBarberId(barberId);
	}
	
	
	public void cancel(Long id) {
		//proveravamo da li nas korisnik otkazuje svoj termin
		String email = SecurityContextHolder.getContext()
			    .getAuthentication()
			    .getName();

		User loggedIn = userRepository.findByEmail(email)
			    .orElseThrow(() -> new RuntimeException("Korisnik nije pronadjen"));
		
	    Appointment app = appointmentRepository.findById(id)
	    		.orElseThrow(() -> new RuntimeException("Termin ne postoji"));
	    
	    if(!app.getUser().getId().equals(loggedIn.getId())) {
	        throw new RuntimeException("Nije tvoj termin!");
	    }
	    if(app.getStatus().equals("CANCELLED")) {
	    	throw new RuntimeException("Termin je vec otkazan!");
	    }
	    app.setStatus("CANCELLED");
	    appointmentRepository.save(app);
	}
	//ovde se nastavlja ono iz repository klase, fixuje race condition
	@Transactional
	public Appointment create(Appointment app) {
		
		if(app.getPocetak() == null) {
			throw new RuntimeException("Treba dodati pocetak!");
		}
		
		BarberServiceId id = new BarberServiceId(app.getBarber().getId(), app.getService().getId());
		Optional<BarberService> barberService = barberServiceRepository.findById(id);
		
		BigDecimal cena;
		if(barberService.isPresent() && barberService.get().getCena_override() != null) {
			cena = barberService.get().getCena_override();
		}
		else {
			cena = app.getService().getCena();
		}
		
		if(!isTerminSlobodan(app.getBarber().getId(), app.getPocetak(), app.getService().getTrajanje_min())) {
			throw new RuntimeException("Termin nije slobodan!");
		}
		
		app.setCena(cena);
		return appointmentRepository.save(app);
	}
	
	public void delete(Long id) {
		appointmentRepository.deleteById(id);
	}
	
	public boolean isTerminSlobodan(Long barberId, LocalDateTime pocetak, Integer trajanje_min) {
		
		LocalDateTime kraj = pocetak.plusMinutes(trajanje_min);
		List<Appointment> termini = appointmentRepository.findByBarberId(barberId);
		for(Appointment t : termini) {
			if(t.getStatus().equals("CANCELLED")) continue;
			if(t.getPocetak() == null || t.getService() == null) {
				throw new RuntimeException("Mora imati pocetak ili u servisu da postoji");
			}
			LocalDateTime postojeciKraj = t.getPocetak().plusMinutes(t.getService().getTrajanje_min());
			if(pocetak.isBefore(postojeciKraj) && kraj.isAfter(t.getPocetak())) {
				return false;
			}
		}
		return true;
	}
	@Transactional
	public Appointment updateAppointmentById(Appointment app) {
		
		   String email = SecurityContextHolder.getContext()
			    .getAuthentication()
			    .getName();

		   User loggedIn = userRepository.findByEmail(email).orElseThrow();
		
		   Appointment existingApp = appointmentRepository.findById(app.getId()).orElseThrow();
		   
		   if (existingApp == null) {
		          return null; 
		   }
		   
		   if(existingApp.getStatus().equals("CANCELLED")) {
			   throw new RuntimeException("Termin je cancelled");
		   }
		   
		   if(!loggedIn.getId().equals(app.getUser().getId())) {
			   throw new RuntimeException("Nije tvoj termin");
		   }
		   existingApp.setBarber(app.getBarber());
		   existingApp.setCena(app.getCena());
		   existingApp.setPocetak(app.getPocetak());
		   existingApp.setService(app.getService());
		   existingApp.setStatus(app.getStatus());
		   existingApp.setUser(app.getUser());
		   
		   if(!isTerminSlobodan(app.getBarber().getId(), app.getPocetak(), app.getService().getTrajanje_min())) {
			   throw new RuntimeException("Termin nije slobodan");
		   }
		   
		   return appointmentRepository.save(existingApp);
	}


}
