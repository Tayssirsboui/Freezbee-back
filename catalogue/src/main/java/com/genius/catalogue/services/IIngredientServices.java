package com.genius.catalogue.services;

import com.genius.catalogue.entities.Ingredient;

import java.util.List;

public interface IIngredientServices {
    List<Ingredient> retrieveAll();
    Ingredient retrieve(Long id);
    Ingredient add(Ingredient ingredient);
    Ingredient update(Ingredient ingredient);
    void remove(Long id);
}
