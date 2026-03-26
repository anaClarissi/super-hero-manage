package com.anaclarissi.super_hero_manager.service;

import com.anaclarissi.super_hero_manager.model.SuperHero;
import com.anaclarissi.super_hero_manager.repository.SuperHeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuperHeroService {

    @Autowired
    private SuperHeroRepository repository;

    public List<SuperHero> findAll() {

        return repository.findAll();

    }

    public SuperHero findById(Long id) {

        Optional<SuperHero> superHero = repository.findById(id);

        return superHero.orElseThrow(() -> new RuntimeException("Erro findById ID: " + id));

    }

    public SuperHero insert(SuperHero superHero) {

        return repository.save(superHero);

    }

    public void deleteById(Long id) {

        try {

            repository.deleteById(id);

        } catch (Exception e) {

            throw new RuntimeException(e.getMessage());

        }

    }

    public SuperHero updateById(Long id, SuperHero superHero) {

        try {

            SuperHero entity = repository.getReferenceById(id);

            updateDate(entity, superHero);

            return repository.save(entity);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    private void updateDate(SuperHero entity, SuperHero superHero) {

        entity.setOriginalName(superHero.getOriginalName());

        entity.setHeroName(superHero.getHeroName());

        entity.setHeroDescription(superHero.getHeroDescription());

        entity.setPowerDescription(superHero.getPowerDescription());

    }

}
