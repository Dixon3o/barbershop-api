package com.example.demo;
import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "barber_services")

public class BarberService {
	
	@EmbeddedId
	private BarberServiceId id;
	
	@ManyToOne
	@JoinColumn(name = "barber_id", nullable = false, insertable = false, updatable = false)
	private Barber barber;
	
	@ManyToOne
	@JoinColumn(name = "service_id", nullable = false, insertable = false, updatable = false)
	private Service service;
	
	@Column
	private BigDecimal cena_override;

	public BarberServiceId getId() {
		return id;
	}

	public void setId(BarberServiceId id) {
		this.id = id;
	}

	public Barber getBarber() {
		return barber;
	}

	public void setBarber(Barber barber) {
		this.barber = barber;
	}

	public Service getService() {
		return service;
	}

	public void setService(Service service) {
		this.service = service;
	}

	public BigDecimal getCena_override() {
		return cena_override;
	}

	public void setCena_override(BigDecimal cena_override) {
		this.cena_override = cena_override;
	}
}