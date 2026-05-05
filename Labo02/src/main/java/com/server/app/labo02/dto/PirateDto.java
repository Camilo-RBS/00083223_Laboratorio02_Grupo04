package com.server.app.labo02.dto;

import lombok.Data;

@Data
public class PirateDto {

    private String name;

    private Double bounty;

    private String crew;

    private Boolean isAlive;

}