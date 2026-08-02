package com.keiba.keiba_ai_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.keiba.keiba_ai_app.entity.Race;

//レースRepository
public interface RaceRepository
        extends JpaRepository<Race, Long> {

}