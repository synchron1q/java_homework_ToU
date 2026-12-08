package com.nexus.city.facade.managers;

import com.nexus.city.model.District;

public class PowerGridManager {
    public void balanceEnergy(District district) {
        district.setEnergyConsumption((int) Math.round(district.getEnergyConsumption() * 0.9));
    }
}
