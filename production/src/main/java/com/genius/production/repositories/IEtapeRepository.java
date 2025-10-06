package com.genius.production.repositories;

import com.genius.production.entities.Etape;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IEtapeRepository extends JpaRepository<Etape, Long> {
}
