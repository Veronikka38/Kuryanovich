package com.bsut.stations.tariff;

import com.bsut.stations.model.Station;

/**
 * Strategy: способ расчёта стоимости обработки вагонов.
 */
public interface TariffStrategy {
    double calculate(Station station, int wagons);
}