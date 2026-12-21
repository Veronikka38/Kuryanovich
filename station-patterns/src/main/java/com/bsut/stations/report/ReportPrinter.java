package com.bsut.stations.report;

import com.bsut.stations.model.Station;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Отчёт о станциях. Формат выбирается через Strategy (Map формат -> стратегия).
 */
public class ReportPrinter {

    private final Map<String, ReportFormat> formats = new HashMap<>();

    public ReportPrinter() {
        formats.put("text", new TextFormat());
        formats.put("csv", new CsvFormat());
        formats.put("html", new HtmlFormat());
        formats.put("json", new JsonFormat());
    }

    public String print(List<Station> stations, String format) {
        ReportFormat strategy = formats.get(format);
        if (strategy == null) {
            throw new IllegalArgumentException("Unknown format: " + format);
        }
        return strategy.format(stations);
    }
}