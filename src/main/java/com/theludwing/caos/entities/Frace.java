package com.theludwing.caos.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Frace {
	
	@Id
	@GeneratedValue(strategy  = GenerationType.IDENTITY)
    private Long id;
	
    private String frace;
    
    @ManyToOne()
    private Long idPlayer;
}






























