package com.ecowatch.runner.integration.kml.kml;

import java.time.YearMonth;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FileNameMonthParser {
    private static final Pattern YYYY_MM =
            Pattern.compile("(20\\d{2}) [-_] (0[1-9]|1[0-2])"); //cria padrão de data

    private static final Pattern MM_YYYY =
            Pattern.compile("(0[1-9]|1[0-2]) [-_] (20\\d{2})]");//padrão de data invertido, qualquer
                                                                        // forma que salvar mês e ano vai ser aceito.

    public static YearMonth parseYearMonth(String filename){
        Matcher a = YYYY_MM.matcher(filename);
        if (a.find()) {
            int year = Integer.parseInt(a.group(1));
            int month = Integer.parseInt(a.group(2));
            return YearMonth.of(year, month);
        }

        Matcher b = MM_YYYY.matcher(filename);
        if (b.find()) {
            int month = Integer.parseInt(b.group(1));
            int year = Integer.parseInt(b.group(2));
            return YearMonth.of(year, month);
        }

        throw new IllegalArgumentException(
                "Nome do arquivo sem mês/ano. Ex: quadrantes_2026-02.kml");

    }
}
