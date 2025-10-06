package com.genius.production.services;

import com.genius.production.dto.ModeleDto;
import com.genius.production.entities.Procede;
import com.genius.production.feign.CatalogueClient;
import com.genius.production.repositories.IProcedeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProcedeServicesImpl implements IProcedeServices {

    private  IProcedeRepository repo;
    private CatalogueClient catalogueClient;
    @Override
    public List<Procede> retrieveAll() { return repo.findAll(); }

    @Override
    public Procede retrieve(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public Procede add(Procede procede) {
        if (procede.getEtapes() != null) {
            // Important : recréer une nouvelle liste propre
            procede.getEtapes().forEach(e -> e.setProcede(procede));
        } else {
            procede.setEtapes(List.of()); // éviter null
        }

        // Sauvegarde en cascade
        return repo.save(procede);
    }


    @Override
    public Procede update(Procede procede) { return repo.save(procede); }

    @Override
    public void remove(Long id) { repo.deleteById(id); }

    public ModeleDto utiliserModele(Long modeleId) {
        return catalogueClient.getModeleById(modeleId);
    }
}
