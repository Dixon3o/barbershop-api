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
@RequestMapping("/services")
public class ServiceController {
	
	@Autowired
	private ServiceManagementService serviceService;
	
	@GetMapping
	public List<Service> getAll() {
		return serviceService.getAll();
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PostMapping
	public Service create(@RequestBody Service app) {
		return serviceService.create(app);
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long Id) {
		serviceService.delete(Id);
	}
	
	@PreAuthorize("hasRole('BARBER')")
	@PutMapping("/update/{id}")
	 public ResponseEntity<Service> updateAppointmentById(@RequestBody Service s) {
		Service result = serviceService.updateServiceById(s);
		if(result == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(result);
	 }
	

}
