package com.ecowatch.runner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

import java.util.Set;

public record CreateMonitorRequestRequest ( //define o que a API aceita para criar um pedido
        @NotBlank
        @Pattern(regexp = "20//d{2} - (0[1-9]|1[0-2])", message = "referenceMonth deve ser YYYY-MM (ex: 2026-02)")
        String referenceMonth,

        @NotEmpty
        Set<@Pattern(regexp = "\\d{2}", message = "Quadrante deve ter 2 diigitos (ex: 07)")String> quadrants, //valida cada item do SET

        @NotBlank
        String requestBy
){}
