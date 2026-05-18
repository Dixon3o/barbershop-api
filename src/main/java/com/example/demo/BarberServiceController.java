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
@RequestMapping("/barber_services")
public class BarberServiceController {
	
	@Autowired
	private BarberServiceManagementService barberServiceManagementService;
	@PreAuthorize("hasRole('BARBER')")
	@GetMapping
	public List<BarberService> getAll(){
		return barberServiceManagementService.getAll();
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PostMapping
	public void create(@RequestBody BarberService barber) {
		barberServiceManagementService.create(barber);
		
	}
	@PreAuthorize("hasRole('BARBER')")
	@DeleteMapping("/{barberId}/{serviceId}")
	public void delete(@PathVariable Long barberId, @PathVariable Long serviceId) {
	    barberServiceManagementService.delete(new BarberServiceId(barberId, serviceId));
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PutMapping("/update/{id}")
	 public ResponseEntity<BarberService> updateAppointmentById(@RequestBody BarberService b) {
		BarberService result = barberServiceManagementService.updateBarberServiceById(b);
		  if(result == null) {
		   return ResponseEntity.notFound().build();
		  }
		  return ResponseEntity.ok(result);
		 }
	
	

}
