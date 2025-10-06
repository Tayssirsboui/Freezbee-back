package com.genius.catalogue.repositories;

import com.genius.catalogue.entities.ModeleIngredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IModeleIngredientRepository extends JpaRepository<ModeleIngredient, Long> {
}
