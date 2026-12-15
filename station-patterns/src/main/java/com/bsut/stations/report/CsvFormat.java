package com.bsut.stations.report;

import com.bsut.stations.model.Station;
import java.util.List;

public class CsvFormat implements ReportFormat {

    @Override
    public String format(List<Station> stations) {
        StringBuilder sb = new StringBuilder("name,type,tracks\n");
        for (Station s : stations) {
            sb.append(s.getName()).append(",").append(s.getType())
                    .append(",").append(s.getTracks()).append("\n");
        }
        return sb.toString();
    }
}