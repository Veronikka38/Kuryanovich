package com.bsut.stations.model;

public class FreightStation extends Station {

    public FreightStation(String name, int tracks) {
        super(name, tracks);
    }

    @Override
    public StationType getType() {
        return StationType.FREIGHT;
    }
}