package com.bsut.stations.report;

import com.bsut.stations.model.Station;
import java.util.List;

public class HtmlFormat implements ReportFormat {

    @Override
    public String format(List<Station> stations) {
        StringBuilder sb = new StringBuilder("<table>");
        for (Station s : stations) {
            sb.append("<tr><td>").append(s.getName())
                    .append("</td><td>").append(s.getType())
                    .append("</td><td>").append(s.getTracks()).append("</td></tr>");
        }
        sb.append("</table>");
        return sb.toString();
    }
}