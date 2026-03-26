package com.anaclarissi.super_hero_manager.controller;

import com.anaclarissi.super_hero_manager.model.SuperHero;
import com.anaclarissi.super_hero_manager.service.SuperHeroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/superhero")
public class SuperHeroController {

    @Autowired
    private SuperHeroService service;

    @GetMapping
    public ResponseEntity<List<SuperHero>> findAll() {

        List<SuperHero> list = service.findAll();

        return ResponseEntity.ok().body(list);

    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<SuperHero> findById(@PathVariable Long id) {

        SuperHero superHero = service.findById(id);

        return ResponseEntity.ok().body(superHero);

    }

    @PostMapping
    public ResponseEntity<SuperHero> insert(@RequestBody SuperHero superHero) {

        superHero = service.insert(superHero);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(superHero.getId()).toUri();

        return ResponseEntity.created(uri).body(superHero);

    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {

        service.deleteById(id);

        return ResponseEntity.noContent().build();

    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<SuperHero> updateById(@PathVariable Long id, @RequestBody SuperHero superHero) {

        superHero = service.updateById(id, superHero);

        return ResponseEntity.ok().body(superHero);

    }


}
