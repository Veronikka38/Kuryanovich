package com.bsut.stations;

import com.bsut.stations.factory.StationFactory;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;
import com.bsut.stations.tariff.DiscountTariff;
import com.bsut.stations.tariff.StandardTariff;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TariffStrategyTest {

    private final Station station = new StationFactory().create(StationType.PASSENGER, "Гомель", 4);

    @Test
    void standardTariff() {
        assertEquals(12.5 * 10 * 4, new StandardTariff().calculate(station, 10));
    }

    @Test
    void discountTariff() {
        assertEquals(12.5 * 10 * 4 * 0.8, new DiscountTariff().calculate(station, 10));
    }
}