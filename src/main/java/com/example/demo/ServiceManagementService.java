package com.example.demo;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class ServiceManagementService {
	@Autowired
	private ServiceRepository serviceRepository;
	
	
	
	public List<com.example.demo.Service> getAll(){
		return serviceRepository.findAll();
	}
	
	public com.example.demo.Service create(com.example.demo.Service app) {
		return serviceRepository.save(app);
	}
	
	public void delete(Long Id) {
		serviceRepository.deleteById(Id);
	}

	public com.example.demo.Service updateServiceById(com.example.demo.Service s) {
		com.example.demo.Service existingService = serviceRepository.findById(s.getId()).orElse(null);
		   if (existingService == null) {
		          return null; 
		   }
		   existingService.setCena(s.getCena());
		   existingService.setNaziv(s.getNaziv());
		   existingService.setTrajanje_min(s.getTrajanje_min());
		  return serviceRepository.save(existingService);
	}
}
