package com.nexus.city.model;

public class CityStatus {
    private final String cityName;
    private final int totalDistricts;
    private final int totalPopulation;
    private final int totalEnergy;

    public CityStatus(String cityName, int totalDistricts, int totalPopulation, int totalEnergy) {
        this.cityName = cityName;
        this.totalDistricts = totalDistricts;
        this.totalPopulation = totalPopulation;
        this.totalEnergy = totalEnergy;
    }

    @Override
    public String toString() {
        return "CityStatus{city='" + cityName + "', districts=" + totalDistricts +
            ", population=" + totalPopulation + ", totalEnergy=" + totalEnergy + " МВт}";
    }
}
