package com.server.app.labo02.services;

import com.server.app.labo02.entities.Pirate;

import java.util.List;
import java.util.UUID;

public interface PirateService {

    void create(Pirate pirate);

    List<Pirate> findAll();

    Pirate findById(UUID id);

    void update(UUID id, Pirate pirate);

    Pirate delete(UUID id);

}