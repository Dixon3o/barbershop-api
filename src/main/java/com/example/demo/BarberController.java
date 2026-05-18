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
@RequestMapping("/barbers")

public class BarberController {
	
	@Autowired
	private BarberAppService barberService;
	
	@GetMapping
	public List<Barber> getAll(){
		return barberService.getAll();
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PostMapping
	public Barber createWithUser(@RequestBody BarberRequest request) {
		return barberService.createWithUser(request.getBarber(), request.getUser());
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long Id) {
		barberService.delete(Id);
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PutMapping("/update/{id}")
	 public ResponseEntity<Barber> updateAppointmentById(@RequestBody Barber b) {
	  Barber result = barberService.updateBarberById(b);
	  if(result == null) {
	   return ResponseEntity.notFound().build();
	  }
	  return ResponseEntity.ok(result);
	 }
}
