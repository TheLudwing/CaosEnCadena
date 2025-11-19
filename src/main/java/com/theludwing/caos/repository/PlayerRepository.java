package com.theludwing.caos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.theludwing.caos.entities.Player;

public interface PlayerRepository extends JpaRepository<Player, Long> {

}
