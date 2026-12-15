package com.bsut.stations.registry;

import com.bsut.stations.model.Station;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Observer: издатель (Subject). Хранит подписчиков и уведомляет их.
 */
public class StationRegistry {

    private final List<Station> stations = new ArrayList<>();
    private final List<StationListener> listeners = new ArrayList<>();

    public void addListener(StationListener listener) {
        listeners.add(listener);
    }

    public void addStation(Station station) {
        stations.add(station);
        for (StationListener listener : listeners) {
            listener.onStationAdded(station);
        }
    }

    public List<Station> getStations() {
        return Collections.unmodifiableList(stations);
    }
}