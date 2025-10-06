package com.genius.catalogue.services;

import com.genius.catalogue.entities.ModeleIngredient;
import com.genius.catalogue.repositories.IModeleIngredientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ModeleIngredientServicesImpl implements IModeleIngredientServices {

    private IModeleIngredientRepository repo;

    @Override
    public List<ModeleIngredient> retrieveAll() { return repo.findAll(); }

    @Override
    public ModeleIngredient retrieve(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public ModeleIngredient add(ModeleIngredient mi) { return repo.save(mi); }

    @Override
    public ModeleIngredient update(ModeleIngredient mi) { return repo.save(mi); }

    @Override
    public void remove(Long id) { repo.deleteById(id); }
}
