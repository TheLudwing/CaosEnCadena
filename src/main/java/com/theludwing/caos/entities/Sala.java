package com.theludwing.caos.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class Sala {
    private Long id;
    private String nombre;   
    private boolean activa;
    
    private int cantJugadores; 
    
    @OneToMany(mappedBy = "idSala")
    private List<Player> players = new ArrayList<>();
}
















