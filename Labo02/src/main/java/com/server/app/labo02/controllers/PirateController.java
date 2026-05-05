package com.server.app.labo02.controllers;

import com.server.app.labo02.dto.PirateDto;
import com.server.app.labo02.entities.Pirate;
import com.server.app.labo02.services.impl.PirateServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/pirates")
@AllArgsConstructor
public class PirateController {

    private final PirateServiceImpl pirateService;

    @PostMapping
    public ResponseEntity<Pirate> create(
            @RequestBody PirateDto pirateDto
    ) {

        Pirate pirate = new Pirate();

        pirate.setName(pirateDto.getName());
        pirate.setBounty(pirateDto.getBounty());
        pirate.setCrew(pirateDto.getCrew());
        pirate.setIsAlive(pirateDto.getIsAlive());

        pirateService.create(pirate);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(pirate);
    }

    @GetMapping
    public ResponseEntity<List<Pirate>> findAll() {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pirate> findById(
            @PathVariable UUID id
    ) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pirate> update(
            @PathVariable UUID id,
            @RequestBody PirateDto pirateDto
    ) {

        Pirate pirate = new Pirate();

        pirate.setId(id);
        pirate.setName(pirateDto.getName());
        pirate.setBounty(pirateDto.getBounty());
        pirate.setCrew(pirateDto.getCrew());
        pirate.setIsAlive(pirateDto.getIsAlive());

        pirateService.update(id, pirate);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirate);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Pirate> delete(
            @PathVariable UUID id
    ) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(pirateService.delete(id));
    }

}