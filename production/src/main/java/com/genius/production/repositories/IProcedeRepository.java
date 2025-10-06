package com.genius.production.repositories;

import com.genius.production.entities.Procede;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProcedeRepository extends JpaRepository<Procede, Long> {
}
