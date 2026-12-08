package com.nexus.city.model;

import com.nexus.city.enums.BuildingType;

public class ResidentialBlock extends Building {
    public ResidentialBlock(String name) {
        super(name, BuildingType.RESIDENTIAL_BLOCK, 18, 160);
    }
}
