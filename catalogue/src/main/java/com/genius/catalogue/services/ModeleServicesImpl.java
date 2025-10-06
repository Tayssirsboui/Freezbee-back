package com.genius.catalogue.services;

import com.genius.catalogue.entities.Modele;
import com.genius.catalogue.repositories.IModeleRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ModeleServicesImpl implements IModeleServices {

    private IModeleRepository repo;

    @Override
    public List<Modele> retrieveAll() { return repo.findAll(); }

    @Override
    public Modele retrieve(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public Modele add(Modele modele) {
        if (modele.getIngredients() != null) {
            modele.getIngredients().forEach(mi -> mi.setModele(modele));
        }
        return repo.save(modele); }



    @Override
    public Modele update(Modele modele) { return repo.save(modele); }

    @Override
    public void remove(Long id) { repo.deleteById(id); }
}
