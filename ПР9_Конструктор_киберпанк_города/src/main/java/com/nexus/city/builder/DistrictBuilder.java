package com.nexus.city.builder;

import com.nexus.city.enums.DistrictType;
import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.model.Building;
import com.nexus.city.model.District;
import com.nexus.city.model.InfrastructureConfig;

public interface DistrictBuilder {
    DistrictBuilder setName(String name);
    DistrictBuilder setType(DistrictType type);
    DistrictBuilder setPopulation(int population);
    DistrictBuilder addBuilding(Building building);
    DistrictBuilder setSecurityLevel(SecurityLevel level);
    DistrictBuilder configureInfrastructure(InfrastructureConfig config);
    District build();
    void reset();
}
