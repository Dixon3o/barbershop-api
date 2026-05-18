package com.example.demo;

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
@RequestMapping("/appointments")
public class AppointmentController {
	
	@Autowired
	private AppointmentService appointmentService;
	
	@PreAuthorize("hasRole('BARBER')")
	@GetMapping
	public List<Appointment> getAll(){
		return appointmentService.getAll();
	}
	
	@PreAuthorize("hasRole('CLIENT')")
	@PostMapping
	public Appointment create (@RequestBody Appointment app) {
		return appointmentService.create(app);
	}
	@PreAuthorize("hasRole('BARBER')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long Id) {
		appointmentService.delete(Id);
	}
	
	@PreAuthorize("hasRole('CLIENT')")
	@GetMapping("/moji/{clientId}")
	public List<Appointment> getByUserId(@PathVariable Long clientId){
		return appointmentService.getByUserId(clientId);
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@GetMapping("/frizer/{barberId}")
	public List<Appointment> getByBarberId(@PathVariable Long barberId){
		return appointmentService.getByBarberId(barberId);
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PutMapping("/update/{id}")
	 public ResponseEntity<Appointment> updateAppointmentById(@RequestBody Appointment app) {
	  Appointment result = appointmentService.updateAppointmentById(app);
	  if(result == null) {
	   return ResponseEntity.notFound().build();
	  }
	  return ResponseEntity.ok(result);
	 }
	
	@PreAuthorize("hasRole('CLIENT')")
	@PutMapping("/cancel/{id}")
	public void cancel(@PathVariable Long Id) {
		appointmentService.cancel(Id);
	}
}
