package com.anaclarissi.super_hero_manager.repository;

import com.anaclarissi.super_hero_manager.model.SuperHero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuperHeroRepository extends JpaRepository<SuperHero, Long> {

}
