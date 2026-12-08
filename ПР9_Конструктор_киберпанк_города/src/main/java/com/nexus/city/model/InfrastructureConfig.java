package com.nexus.city.model;

public class InfrastructureConfig {
    private boolean hasMetroStation;
    private boolean hasPowerPlant;
    private int roadQuality;
    private boolean hasWaterTreatment;
    private boolean hasCyberDefense;

    public InfrastructureConfig(
        boolean hasMetroStation,
        boolean hasPowerPlant,
        int roadQuality,
        boolean hasWaterTreatment,
        boolean hasCyberDefense
    ) {
        this.hasMetroStation = hasMetroStation;
        this.hasPowerPlant = hasPowerPlant;
        this.roadQuality = Math.max(1, Math.min(10, roadQuality));
        this.hasWaterTreatment = hasWaterTreatment;
        this.hasCyberDefense = hasCyberDefense;
    }

    public boolean isHasMetroStation() {
        return hasMetroStation;
    }

    public boolean isHasPowerPlant() {
        return hasPowerPlant;
    }

    public int getRoadQuality() {
        return roadQuality;
    }

    public void setRoadQuality(int roadQuality) {
        this.roadQuality = Math.max(1, Math.min(10, roadQuality));
    }

    public boolean isHasWaterTreatment() {
        return hasWaterTreatment;
    }

    public boolean isHasCyberDefense() {
        return hasCyberDefense;
    }

    public void setHasCyberDefense(boolean hasCyberDefense) {
        this.hasCyberDefense = hasCyberDefense;
    }
}
