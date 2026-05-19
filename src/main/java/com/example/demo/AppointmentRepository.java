package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;


@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
	
	//ovo u sustini pomaze kod race conditiona tj 2 klijenta ne mogu zakazati isti termin u isto vreme
	
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	List<Appointment> findByBarberId (Long barberId);
	List<Appointment> findByUserId (Long clientId);

}
