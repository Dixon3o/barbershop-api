package com.example.demo;
import java.math.BigDecimal;

import jakarta.persistence.*;

@Entity
@Table(name = "services")

public class Service {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@Column(nullable = false)
	private String naziv;
	
	@Column(nullable = false)
	private Integer trajanje_min;
	
	@Column(nullable = false)
	private BigDecimal cena;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Integer getTrajanje_min() {
		return trajanje_min;
	}

	public void setTrajanje_min(Integer trajanje_min) {
		this.trajanje_min = trajanje_min;
	}

	public BigDecimal getCena() {
		return cena;
	}

	public void setCena(BigDecimal cena) {
		this.cena = cena;
	}
	
	

}
