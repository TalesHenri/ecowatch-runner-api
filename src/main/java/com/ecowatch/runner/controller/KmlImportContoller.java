package com.ecowatch.runner.controller;

import com.ecowatch.runner.dto.KmlImportResponse;
import com.ecowatch.runner.service.KmlImportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController //classe expõe endpoints REST
@RequestMapping("/imports") //define prefixo da rota
@RequiredArgsConstructor //cria construtor com campos final
public class KmlImportContoller {
    private final KmlImportService service;

    @PostMapping(value = "/kml") //endpoint sera /imports/kml
    public KmlImportResponse importMonthlyKml( //retorna o DTO do service
            @RequestPart("file") org.springframework.web.multipart.MultipartFile file, //receber arquivo com nome do campo no form-data: file
                                                                                       //MultipartFile representa arquivo enviado
            @RequestParam("monitoredBy") String monitoredBy //recebe um parametro de texto do formulario
    ) throws Exception {
        return service.importMonthlyKml(
                file.getOriginalFilename(), //pega nome do arquivo (para pegar mes/ano)
                file.getInputStream(), //converte o upload para fluxo de leitura
                monitoredBy
        );

    }
}
