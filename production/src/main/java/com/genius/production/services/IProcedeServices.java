package com.genius.production.services;

import com.genius.production.dto.ModeleDto;
import com.genius.production.entities.Procede;
import java.util.List;

public interface IProcedeServices {
    List<Procede> retrieveAll();
    Procede retrieve(Long id);
    Procede add(Procede procede);
    Procede update(Procede procede);
    void remove(Long id);
    ModeleDto utiliserModele(Long modeleId);
}
