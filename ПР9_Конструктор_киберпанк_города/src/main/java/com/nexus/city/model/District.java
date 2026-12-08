package com.nexus.city.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.nexus.city.enums.DistrictType;
import com.nexus.city.enums.SecurityLevel;

public class District {
    private String name;
    private DistrictType type;
    private int population;
    private int buildingCount;
    private double area;
    private SecurityLevel securityLevel;
    private int energyConsumption;
    private List<Building> buildings;
    private InfrastructureConfig infrastructure;

    public District(
        String name,
        DistrictType type,
        int population,
        double area,
        SecurityLevel securityLevel,
        int energyConsumption,
        List<Building> buildings,
        InfrastructureConfig infrastructure
    ) {
        this.name = name;
        this.type = type;
        this.population = population;
        this.buildingCount = buildings.size();
        this.area = area;
        this.securityLevel = securityLevel;
        this.energyConsumption = energyConsumption;
        this.buildings = new ArrayList<>(buildings);
        this.infrastructure = infrastructure;
    }

    public String getName() {
        return name;
    }

    public DistrictType getType() {
        return type;
    }

    public int getPopulation() {
        return population;
    }

    public int getBuildingCount() {
        return buildingCount;
    }

    public double getArea() {
        return area;
    }

    public SecurityLevel getSecurityLevel() {
        return securityLevel;
    }

    public void setSecurityLevel(SecurityLevel securityLevel) {
        this.securityLevel = securityLevel;
    }

    public int getEnergyConsumption() {
        return energyConsumption;
    }

    public void setEnergyConsumption(int energyConsumption) {
        this.energyConsumption = Math.max(0, energyConsumption);
    }

    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    public InfrastructureConfig getInfrastructure() {
        return infrastructure;
    }

    public String getInfo() {
        return name + " [" + type + " | Население: " + population +
            " | Здания: " + buildingCount + " | Безопасность: " + securityLevel +
            " | Энергия: " + energyConsumption + " МВт]";
    }
}
