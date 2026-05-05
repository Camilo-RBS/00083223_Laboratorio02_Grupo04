package com.server.app.labo02.services.impl;

import com.server.app.labo02.entities.Pirate;
import com.server.app.labo02.repositories.PirateRepository;
import com.server.app.labo02.services.PirateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PirateServiceImpl implements PirateService {

    private final PirateRepository pirateRepository;

    @Override
    public void create(Pirate pirate) {
        pirateRepository.save(pirate);
    }

    @Override
    public List<Pirate> findAll() {
        return pirateRepository.findAll();
    }

    @Override
    public Pirate findById(UUID id) {
        return pirateRepository.findById(id).orElse(null);
    }

    @Override
    public void update(UUID id, Pirate pirate) {

        Pirate existPirate = pirateRepository.findById(id).orElse(null);

        if (existPirate != null) {

            existPirate.setName(pirate.getName());
            existPirate.setBounty(pirate.getBounty());
            existPirate.setCrew(pirate.getCrew());
            existPirate.setIsAlive(pirate.getIsAlive());

            pirateRepository.save(existPirate);
        }
    }

    @Override
    public Pirate delete(UUID id) {

        Pirate existPirate = pirateRepository.findById(id).orElse(null);

        if (existPirate != null) {
            pirateRepository.deleteById(id);
        }

        return existPirate;
    }
}