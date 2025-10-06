package com.genius.production.controllers;

import com.genius.production.dto.ModeleDto;
import com.genius.production.entities.Procede;
import com.genius.production.services.IProcedeServices;
import com.genius.production.services.ProcedeServicesImpl;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/production/procedes")
public class ProcedeController {

    private final ProcedeServicesImpl procedeServicesImpl;
    private  IProcedeServices service;

    @GetMapping("/all")
    public List<Procede> getAll() { return service.retrieveAll(); }

    @GetMapping("/{id}")
    public Procede getOne(@PathVariable Long id) { return service.retrieve(id); }

    @PostMapping("/add")
    public Procede add(@RequestBody Procede procede) { return service.add(procede); }

    @PutMapping("/update")
    public Procede update(@RequestBody Procede procede) { return service.update(procede); }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.remove(id); }

    @GetMapping("/use-modele/{id}")
    public ModeleDto useModele(@PathVariable Long id) {
        return procedeServicesImpl.utiliserModele(id);
    }
}
