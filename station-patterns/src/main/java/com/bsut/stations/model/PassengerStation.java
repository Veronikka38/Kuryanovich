package com.bsut.stations.model;

public class PassengerStation extends Station {

    public PassengerStation(String name, int tracks) {
        super(name, tracks);
    }

    @Override
    public StationType getType() {
        return StationType.PASSENGER;
    }
}