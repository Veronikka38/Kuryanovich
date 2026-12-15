package com.bsut.stations;

import com.bsut.stations.factory.StationFactory;
import com.bsut.stations.model.Station;
import com.bsut.stations.model.StationType;
import com.bsut.stations.registry.StationRegistry;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StationRegistryTest {

    @Test
    void notifiesListeners() {
        StationRegistry registry = new StationRegistry();
        List<String> names = new ArrayList<>();
        registry.addListener(s -> names.add(s.getName()));

        Station s = new StationFactory().create(StationType.PASSENGER, "Гомель", 8);
        registry.addStation(s);

        assertEquals(1, registry.getStations().size());
        assertEquals(List.of("Гомель"), names);
    }
}