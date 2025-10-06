package com.genius.catalogue.controllers;

import com.genius.catalogue.entities.Ingredient;
import com.genius.catalogue.services.IIngredientServices;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/catalogue/ingredients")
public class IngredientController {

    private  IIngredientServices service;

    @GetMapping("/all")
    public List<Ingredient> getAll() { return service.retrieveAll(); }

    @GetMapping("/{id}")
    public Ingredient getOne(@PathVariable Long id) { return service.retrieve(id); }

    @PostMapping("/add")
    public Ingredient add(@RequestBody Ingredient ingredient) { return service.add(ingredient); }

    @PutMapping("/update")
    public Ingredient update(@RequestBody Ingredient ingredient) { return service.update(ingredient); }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) { service.remove(id); }
}
