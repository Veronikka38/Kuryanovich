package com.bsut.stations.factory;

import com.bsut.stations.model.FreightStation;
import com.bsut.stations.model.PassengerStation;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;

/**
 * Factory: создание станции нужного типа по перечислению.
 * Вызывающий код не знает конкретных классов.
 */
public class StationFactory {

    public Station create(StationType type, String name, int tracks) {
        return switch (type) {
            case PASSENGER -> new PassengerStation(name, tracks);
            case FREIGHT -> new FreightStation(name, tracks);
        };
    }
}