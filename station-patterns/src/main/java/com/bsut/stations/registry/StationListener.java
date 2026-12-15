package com.bsut.stations.registry;

import com.bsut.stations.model.Station;

public interface StationListener {
    void onStationAdded(Station station);
}