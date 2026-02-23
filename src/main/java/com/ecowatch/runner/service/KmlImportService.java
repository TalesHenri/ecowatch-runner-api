package com.ecowatch.runner.service;

import com.ecowatch.runner.dto.KmlImportResponse;
import com.ecowatch.runner.entity.MonitoredQuadrant;
import com.ecowatch.runner.integration.kml.kml.FileNameMonthParser;
import com.ecowatch.runner.integration.kml.kml.KmlQuadrantExtractor;
import com.ecowatch.runner.repository.MonitoredQuadrantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service //camada de regra
@RequiredArgsConstructor //injeta dependencias via construtor
public class KmlImportService {
    private final KmlQuadrantExtractor extractor; //final garante que a dependencia não muda
    private final MonitoredQuadrantRepository repo;

    @Transactional //podemos salvar varios registros onde ou salva tudo certou ou falha tudo.
    public KmlImportResponse importMonthlyKml
            (String originalFileName, InputStream kmlStream,String monitoredBy){

        if (originalFileName == null || originalFileName.isBlank()) { //evita nullPointer
            throw new IllegalArgumentException("Nome do arquivo é obrigatório com mês/ano.");
        }

        if (monitoredBy == null || monitoredBy.isBlank()) {
            throw new IllegalArgumentException("Campo 'monitoredBy' é obrigatório.");
        }

        YearMonth ym = FileNameMonthParser.parseYearMonth(originalFileName);
        String referenceMonth = ym.toString(); //referenceMonth é a forma emque guardamos no banco de dados

        Set<String> quadrants = extractor.extractQuadrants(kmlStream); //chama parser de kml

        if (quadrants.isEmpty()) {
            throw new IllegalArgumentException
                    ("Nenhum quadrante foi encontrado no Kml (verifique nome/descrição.");
        }

        List<String> warnings = new ArrayList<>(); //para retornar mensagens em ordem e com repetição caso necessario
        int saved = 0;

        for (String q : quadrants) {//inicio do loop para checar nos quadrantes se ja existe e salvar se não existir
            boolean already = repo.existsByQuadrantCodeAndReferenceMonth(q, referenceMonth);//pergunta se existe registro desse quadrante neste mês
            if (already) {
                warnings.add("Quadrante " + q + "já foi monitorado em " + referenceMonth + ".");
                continue;
            }

            MonitoredQuadrant entity = MonitoredQuadrant.builder()
                    .quadrantCode(q)
                    .referenceMonth(referenceMonth)
                    .monitoredBy(monitoredBy)
                    .source("KML_IMPORT") //guarda origem
                    .build(); //cria o objetod de forma legivel

            repo.save(entity); //faz insert
            saved++; //conta para a resposta
        }

        return new KmlImportResponse(
                referenceMonth, //mes detectado
                quadrants.size(), //total de quadrates
                saved, //quantos novos salvou
                warnings //warning dos ja monitorados
        );

    }
}
