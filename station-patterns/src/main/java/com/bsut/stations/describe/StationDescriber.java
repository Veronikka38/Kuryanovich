package com.bsut.stations.describe;

import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Краткое описание станции по её типу.
 * Описания выбираются из Map по типу станции.
 */
public class StationDescriber {

    private final Map<StationType, Function<Station, String>> describers = new HashMap<>();

    public StationDescriber() {
        describers.put(StationType.PASSENGER,
                station -> "Пассажирская станция: " + station.getName());
        describers.put(StationType.FREIGHT,
                station -> "Грузовая станция: " + station.getName());
    }

    public String describe(Station station) {
        Function<Station, String> f = describers.get(station.getType());
        if (f == null) {
            return "Станция: " + station.getName();
        }
        return f.apply(station);
    }
}