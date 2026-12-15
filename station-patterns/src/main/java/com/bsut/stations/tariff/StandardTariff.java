package com.bsut.stations.tariff;

import com.bsut.stations.model.Station;

public class StandardTariff implements TariffStrategy {

    private static final double BASE_RATE = 12.5;

    @Override
    public double calculate(Station station, int wagons) {
        return BASE_RATE * wagons * station.getTracks();
    }
}