package com.genius.catalogue.services;

import com.genius.catalogue.entities.Ingredient;
import com.genius.catalogue.repositories.IIngredientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class IngredientServicesImpl implements IIngredientServices {

    private  IIngredientRepository repo;

    @Override
    public List<Ingredient> retrieveAll() { return repo.findAll(); }

    @Override
    public Ingredient retrieve(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public Ingredient add(Ingredient ingredient) { return repo.save(ingredient); }

    @Override
    public Ingredient update(Ingredient ingredient) { return repo.save(ingredient); }

    @Override
    public void remove(Long id) { repo.deleteById(id); }
}
