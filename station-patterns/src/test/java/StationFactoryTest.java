package com.bsut.stations;

import com.bsut.stations.factory.StationFactory;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StationFactoryTest {

    private final StationFactory factory = new StationFactory();

    @Test
    void createsPassengerStation() {
        Station s = factory.create(StationType.PASSENGER, "Гомель", 8);
        assertEquals(StationType.PASSENGER, s.getType());
        assertEquals("Гомель", s.getName());
        assertEquals(8, s.getTracks());
    }

    @Test
    void createsFreightStation() {
        Station s = factory.create(StationType.FREIGHT, "Жлобин", 12);
        assertEquals(StationType.FREIGHT, s.getType());
        assertEquals(12, s.getTracks());
    }
}