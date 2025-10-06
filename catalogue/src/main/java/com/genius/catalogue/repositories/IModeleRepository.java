package com.genius.catalogue.repositories;

import com.genius.catalogue.entities.Modele;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IModeleRepository extends JpaRepository<Modele, Long> {
}
