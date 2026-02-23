package com.ecowatch.runner.integration.kml.kml;

import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

@Component
public class KmlQuadrantExtractor {
    private static final Pattern QUADRANT_PATTERN = Pattern.compile("\\b(\\d{2})\\b");
    public Set<String> extractQuadrants(InputStream kmlInputStream){
        try {
            Document doc = DocumentBuilderFactory.newInstance()//cria fabrica do parser
                    .newDocumentBuilder() //cria leitor
                    .parse(kmlInputStream); //le xml e monta Document

            Set<String> quadrants = new LinkedHashSet<>(); // evita duplicados e mantem ordem

            quadrants.addAll(extractFromTag(doc, "name")); // busca nome e descrição no nome do arquivo
            quadrants.addAll(extractFromTag(doc, "description"));

            return quadrants;
        } catch (Exception e) {
            throw new IllegalArgumentException(
                    "Falha ao ler KML: arquivo invalido ou mal formatado", e);
             }

        }

    private Set<String> extractFromTag(Document doc, String tagName) {
        NodeList nodes = doc.getElementsByTagName(tagName); //devolve todas as tags name do documento
        Set<String> out = new LinkedHashSet<>();
        for (int i = 0; i < nodes.getLength(); i++) { //nodes.getLength() é qnts tags existem. Vamos de 0 até o ultimo indice
            String text = nodes.item(i).getTextContent();//nodes.item(i) pega tag atual; getTextContent() pega texto dentro da tag
            Matcher m = QUADRANT_PATTERN.matcher(text); //aplica regra ao texto
            while (m.find()) { //acha proxima ocorrencia do padrao
                out.add(m.group(1)); //adiciona Set ao conteudo do grupo 1
            }
        }
        return out; //fecha o for e retorna quadrantes encontrados naquela tag
    }
}

