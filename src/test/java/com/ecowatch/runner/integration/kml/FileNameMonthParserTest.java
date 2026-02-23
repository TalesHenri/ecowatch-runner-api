package com.ecowatch.runner.integration.kml;

import com.ecowatch.runner.integration.kml.kml.FileNameMonthParser;
import org.junit.jupiter.api.Test;

import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.*;

class FileNameMonthParserTest {

    @Test
    void shouldParseYearMonth_whenFilenameIsYYYY_MM() {
        YearMonth ym = FileNameMonthParser.parseYearMonth("quadrantes_2026-02.kml");
        assertEquals(YearMonth.of(2026, 2), ym);
    }

    @Test
    void shouldParseYearMonth_whenFilenameIsMM_YYYY() {
        YearMonth ym = FileNameMonthParser.parseYearMonth("02-2026_quadrantes.kml");
        assertEquals(YearMonth.of(2026, 2), ym);
    }

    @Test
    void shouldThrow_whenFilenameHasNoMonthYear() {
        assertThrows(IllegalArgumentException.class,
                () -> FileNameMonthParser.parseYearMonth("quadrantes_fevereiro.kml"));
    }
}