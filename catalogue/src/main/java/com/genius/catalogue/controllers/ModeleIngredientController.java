package com.genius.catalogue.controllers;

import com.genius.catalogue.entities.ModeleIngredient;
import com.genius.catalogue.services.IModeleIngredientServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/catalogue/modele-ingredients")
public class ModeleIngredientController {

    private IModeleIngredientServices service;

    @GetMapping("/all")
    public List<ModeleIngredient> getAll() { return service.retrieveAll(); }

    @GetMapping("/{id}")
    public ModeleIngredient getOne(@PathVariable Long id) { return service.retrieve(id); }

    @PostMapping("/add")
    public ModeleIngredient add(@RequestBody ModeleIngredient mi) { return service.add(mi); }

    @PutMapping("/update")
    public ModeleIngredient update(@RequestBody ModeleIngredient mi) { return service.update(mi); }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.remove(id); }
}
