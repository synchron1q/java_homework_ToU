package com.nexus.city.facade.managers;

import com.nexus.city.model.District;

public class EcologyManager {
    public String checkAirQuality(District district) {
        if (!district.getInfrastructure().isHasWaterTreatment()) {
            return "Требуется установка очистных систем";
        }
        return "В норме";
    }
}
