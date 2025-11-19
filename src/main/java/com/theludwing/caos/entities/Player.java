package com.theludwing.caos.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Player {
	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY)
	private Long id;
	private Long nombre;
	private boolean admin;
	
	@ManyToOne()
	private Long idSala;
	
	@OneToMany(mappedBy = "idPlayer")
	private List<Frace> fraces = new ArrayList<>();
}
















