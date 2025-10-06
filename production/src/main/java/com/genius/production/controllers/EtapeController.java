package com.genius.production.controllers;

import com.genius.production.entities.Etape;
import com.genius.production.services.IEtapeServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/production/etapes")
public class EtapeController {

    private  IEtapeServices service;

    @GetMapping("/all")
    public List<Etape> getAll() { return service.retrieveAll(); }

    @GetMapping("/{id}")
    public Etape getOne(@PathVariable Long id) { return service.retrieve(id); }

    @PostMapping("/add")
    public Etape add(@RequestBody Etape etape) { return service.add(etape); }

    @PutMapping("/update")
    public Etape update(@RequestBody Etape etape) { return service.update(etape); }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.remove(id); }
}
