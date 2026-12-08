package com.nexus.city.model;

public class MaintenanceTask {
    private final String districtName;
    private final String description;

    public MaintenanceTask(String districtName, String description) {
        this.districtName = districtName;
        this.description = description;
    }

    @Override
    public String toString() {
        return districtName + ": " + description;
    }
}
