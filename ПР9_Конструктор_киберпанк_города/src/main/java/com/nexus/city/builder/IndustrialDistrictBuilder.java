package com.nexus.city.builder;

import java.util.ArrayList;
import java.util.List;
import com.nexus.city.enums.DistrictType;
import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.exception.InvalidDistrictException;
import com.nexus.city.model.Building;
import com.nexus.city.model.District;
import com.nexus.city.model.InfrastructureConfig;

public class IndustrialDistrictBuilder implements DistrictBuilder {
    private String name;
    private DistrictType type = DistrictType.INDUSTRIAL;
    private int population;
    private List<Building> buildings = new ArrayList<>();
    private SecurityLevel securityLevel = SecurityLevel.MEDIUM;
    private InfrastructureConfig infrastructure = new InfrastructureConfig(false, true, 5, true, false);

    @Override
    public DistrictBuilder setName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public DistrictBuilder setType(DistrictType type) {
        this.type = type;
        return this;
    }

    @Override
    public DistrictBuilder setPopulation(int population) {
        this.population = population;
        return this;
    }

    @Override
    public DistrictBuilder addBuilding(Building building) {
        this.buildings.add(building);
        return this;
    }

    @Override
    public DistrictBuilder setSecurityLevel(SecurityLevel level) {
        this.securityLevel = level;
        return this;
    }

    @Override
    public DistrictBuilder configureInfrastructure(InfrastructureConfig config) {
        this.infrastructure = config;
        return this;
    }

    @Override
    public District build() {
        if (name == null || name.isBlank() || population <= 0) {
            throw new InvalidDistrictException("Некорректные параметры промышленного района.");
        }
        int energy = 200;
        for (Building b : buildings) {
            energy += b.getEnergyConsumption();
        }
        District result = new District(name, type, population, 12.5, securityLevel, energy, buildings, infrastructure);
        reset();
        return result;
    }

    @Override
    public void reset() {
        name = null;
        type = DistrictType.INDUSTRIAL;
        population = 0;
        buildings = new ArrayList<>();
        securityLevel = SecurityLevel.MEDIUM;
        infrastructure = new InfrastructureConfig(false, true, 5, true, false);
    }
}
