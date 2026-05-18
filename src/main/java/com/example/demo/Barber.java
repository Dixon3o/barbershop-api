package com.example.demo;
import jakarta.persistence.*;

@Entity
@Table(name = "barbers")

public class Barber {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@Column
	private String opis;
	
	@Column
	private String slika_url;
	
	@OneToOne
	@JoinColumn(name = "user_id", nullable = false)
	private User user;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public String getOpis() {
		return opis;
	}

	public void setOpis(String opis) {
		this.opis = opis;
	}

	public String getSlika_url() {
		return slika_url;
	}

	public void setSlika_url(String slika_url) {
		this.slika_url = slika_url;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	

}
