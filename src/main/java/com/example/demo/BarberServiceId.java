package com.example.demo;
import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.*;

@Embeddable
public class BarberServiceId implements Serializable{

	@Column(name = "barber_id", nullable = false)
	private Long barberId;
	@Column(name = "servide_id", nullable = false)
	private Long serviceId;
	
	public BarberServiceId() {
		
	}
	
	public BarberServiceId(Long barberId, Long serviceId) {
		super();
		this.barberId = barberId;
		this.serviceId = serviceId;
	}

	public Long getBarberId() {
		return barberId;
	}

	public void setBarberId(Long barberId) {
		barberId = barberId;
	}

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		serviceId = serviceId;
	}

	public boolean equals(Object o) {
		if (o == null) {
			return false;
		}
		if(this == o) {
			return true;
		}
		if(!(o instanceof BarberServiceId)) {
			return false;
		}
		
		BarberServiceId other = (BarberServiceId) o;
		
		if(!(Objects.equals(this.barberId, other.barberId))) {
			return false;
		}
		if(!(Objects.equals(this.serviceId, other.serviceId))) {
			return false;
		}
		return true;
	}
	
	public int hashCode() {
		int h = 7;
		h = 31 * h + Long.hashCode(barberId);
		h = 31 * h + Long.hashCode(serviceId);
		return h;
		
	}
	
}
