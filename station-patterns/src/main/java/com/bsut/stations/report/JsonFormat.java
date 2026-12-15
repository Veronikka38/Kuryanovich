package com.bsut.stations.report;

import com.bsut.stations.model.Station;
import java.util.List;

/**
 * Формат отчёта JSON: массив объектов с полями name, type, tracks.
 */
public class JsonFormat implements ReportFormat {

    @Override
    public String format(List<Station> stations) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < stations.size(); i++) {
            Station s = stations.get(i);
            if (i > 0) sb.append(",");
            sb.append("{\"name\":\"").append(s.getName())
                    .append("\",\"type\":\"").append(s.getType())
                    .append("\",\"tracks\":").append(s.getTracks()).append("}");
        }
        sb.append("]");
        return sb.toString();
    }
}