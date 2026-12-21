package com.bsut.stations;

import com.bsut.stations.factory.StationFactory;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;
import com.bsut.stations.report.ReportPrinter;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReportPrinterTest {

    private final List<Station> stations = List.of(
            new StationFactory().create(StationType.PASSENGER, "Гомель", 8),
            new StationFactory().create(StationType.FREIGHT, "Жлобин", 12)
    );

    private final ReportPrinter printer = new ReportPrinter();

    @Test
    void textFormat() {
        String out = printer.print(stations, "text");
        assertTrue(out.contains("Гомель"));
        assertTrue(out.contains("tracks=8"));
    }

    @Test
    void csvFormat() {
        String out = printer.print(stations, "csv");
        assertTrue(out.startsWith("name,type,tracks\n"));
        assertTrue(out.contains("Гомель,PASSENGER,8"));
    }

    @Test
    void htmlFormat() {
        String out = printer.print(stations, "html");
        assertTrue(out.startsWith("<table>"));
        assertTrue(out.contains("<td>Жлобин</td>"));
    }

    @Test
    void unknownFormatThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> printer.print(stations, "xml"));
    }
    @Test
    void jsonFormat() {
        String out = printer.print(stations, "json");
        assertTrue(out.startsWith("["));
        assertTrue(out.endsWith("]"));
        assertTrue(out.contains("{\"name\":\"Гомель\",\"type\":\"PASSENGER\",\"tracks\":8}"));
        assertTrue(out.contains("{\"name\":\"Жлобин\",\"type\":\"FREIGHT\",\"tracks\":12}"));
    }
}