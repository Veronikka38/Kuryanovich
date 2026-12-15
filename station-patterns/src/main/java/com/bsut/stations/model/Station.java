package com.bsut.stations.model;

public abstract class Station {

    private final String name;
    private final int tracks;

    protected Station(String name, int tracks) {
        this.name = name;
        this.tracks = tracks;
    }

    public String getName() {
        return name;
    }

    public int getTracks() {
        return tracks;
    }

    public abstract StationType getType();
}