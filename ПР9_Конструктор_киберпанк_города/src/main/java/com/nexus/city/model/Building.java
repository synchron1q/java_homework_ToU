package com.nexus.city.model;

import com.nexus.city.enums.BuildingType;

public abstract class Building {
    protected String name;
    protected BuildingType type;
    protected int floors;
    protected int energyConsumption;

    public Building(String name, BuildingType type, int floors, int energyConsumption) {
        this.name = name;
        this.type = type;
        this.floors = floors;
        this.energyConsumption = energyConsumption;
    }

    public String getName() {
        return name;
    }

    public BuildingType getType() {
        return type;
    }

    public int getFloors() {
        return floors;
    }

    public int getEnergyConsumption() {
        return energyConsumption;
    }
}
