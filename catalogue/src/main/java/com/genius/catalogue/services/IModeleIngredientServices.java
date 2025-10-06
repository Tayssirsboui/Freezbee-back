package com.genius.catalogue.services;

import com.genius.catalogue.entities.ModeleIngredient;

import java.util.List;

public interface IModeleIngredientServices {
    List<ModeleIngredient> retrieveAll();
    ModeleIngredient retrieve(Long id);
    ModeleIngredient add(ModeleIngredient mi);
    ModeleIngredient update(ModeleIngredient mi);
    void remove(Long id);
}
