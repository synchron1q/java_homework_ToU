package com.nexus.city.model;

import com.nexus.city.enums.BuildingType;

public class Factory extends Building {
    public Factory(String name) {
        super(name, BuildingType.FACTORY, 4, 420);
    }
}
