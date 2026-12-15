package com.bsut.stations.report;

import com.bsut.stations.model.Station;
import java.util.List;

public class TextFormat implements ReportFormat {

    @Override
    public String format(List<Station> stations) {
        StringBuilder sb = new StringBuilder("Stations:\n");
        for (Station s : stations) {
            sb.append(s.getName()).append(" (").append(s.getType())
                    .append(", tracks=").append(s.getTracks()).append(")\n");
        }
        return sb.toString();
    }
}