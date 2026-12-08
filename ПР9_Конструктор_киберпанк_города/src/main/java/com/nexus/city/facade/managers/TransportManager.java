package com.nexus.city.facade.managers;

import com.nexus.city.model.District;

public class TransportManager {
    public void optimizeRoads(District district) {
        int current = district.getInfrastructure().getRoadQuality();
        district.getInfrastructure().setRoadQuality(current + 1);
    }
}
