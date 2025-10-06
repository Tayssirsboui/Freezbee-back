package com.genius.catalogue.controllers;

import com.genius.catalogue.entities.Modele;
import com.genius.catalogue.services.IModeleServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/catalogue/modeles")
public class ModeleController {

    private  IModeleServices service;

    @GetMapping("/all")
    public List<Modele> getAll() { return service.retrieveAll(); }

    @GetMapping("/{id}")
    public Modele getOne(@PathVariable Long id) { return service.retrieve(id); }

    @PostMapping("/add")
    public Modele add(@RequestBody Modele modele) { return service.add(modele); }

    @PutMapping("/update")
    public Modele update(@RequestBody Modele modele) { return service.update(modele); }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.remove(id); }
}
