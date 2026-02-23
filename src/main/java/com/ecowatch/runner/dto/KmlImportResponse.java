package com.ecowatch.runner.dto;

import java.util.List;

public record KmlImportResponse ( //classe imutavel e simples para carregar dados.
    String referenceMonth,
    int totalQuadrantsFound,
    int newQuadrantsSaved,
    List<String> warnings
){}
