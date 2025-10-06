package com.genius.production.dto;

import lombok.Data;

@Data
public class ModeleDto {
    private Long id;
    private String nom;
    private String description;
    private Double prixUnitaireHT;
    private String gamme;
}
