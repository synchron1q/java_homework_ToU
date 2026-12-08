package com.nexus.city.model;

import com.nexus.city.enums.BuildingType;

public class Skyscraper extends Building {
    public Skyscraper(String name) {
        super(name, BuildingType.SKYSCRAPER, 65, 310);
    }
}
