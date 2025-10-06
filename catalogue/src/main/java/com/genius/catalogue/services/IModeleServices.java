package com.genius.catalogue.services;

import com.genius.catalogue.entities.Modele;

import java.util.List;

public interface IModeleServices {
    List<Modele> retrieveAll();
    Modele retrieve(Long id);
    Modele add(Modele modele);
    Modele update(Modele modele);
    void remove(Long id);
}
