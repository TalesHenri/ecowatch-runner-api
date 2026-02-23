package com.ecowatch.runner.controller;

import com.ecowatch.runner.dto.CreateMonitorRequestRequest;
import com.ecowatch.runner.dto.MonitorRequestResponse;
import com.ecowatch.runner.service.MonitorRequestService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/monitor-requests") //define rota base
@RequiredArgsConstructor
public class MonitorRequestController {
    private final MonitorRequestService service;

    @PostMapping //cria endpoint
    public MonitorRequestResponse create(@RequestBody @Valid CreateMonitorRequestRequest req){ //recebe JSON (@RequestBody),
                                                                                // valida DTO automaticamente(@Valid)
        return service.create(req); //chama o service e retorna resposta
    }
    @GetMapping("/{id}")
    public MonitorRequestResponse getById(@PathVariable Long id){
        return service.getById(id);
    }
}

