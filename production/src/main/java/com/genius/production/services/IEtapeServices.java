package com.genius.production.services;

import com.genius.production.entities.Etape;
import java.util.List;

public interface IEtapeServices {
    List<Etape> retrieveAll();
    Etape retrieve(Long id);
    Etape add(Etape etape);
    Etape update(Etape etape);
    void remove(Long id);
}
