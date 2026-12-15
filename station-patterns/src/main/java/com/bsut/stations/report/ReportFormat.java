package com.bsut.stations.report;

import com.bsut.stations.model.Station;
import java.util.List;

/**
 * Strategy: способ форматирования отчёта о станциях.
 */
public interface ReportFormat {
    String format(List<Station> stations);
}