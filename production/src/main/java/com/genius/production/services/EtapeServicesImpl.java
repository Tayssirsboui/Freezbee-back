package com.genius.production.services;

import com.genius.production.entities.Etape;
import com.genius.production.repositories.IEtapeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EtapeServicesImpl implements IEtapeServices {

    private IEtapeRepository repo;

    @Override
    public List<Etape> retrieveAll() { return repo.findAll(); }

    @Override
    public Etape retrieve(Long id) { return repo.findById(id).orElse(null); }

    @Override
    public Etape add(Etape etape) { return repo.save(etape); }

    @Override
    public Etape update(Etape etape) { return repo.save(etape); }

    @Override
    public void remove(Long id) { repo.deleteById(id); }
}
