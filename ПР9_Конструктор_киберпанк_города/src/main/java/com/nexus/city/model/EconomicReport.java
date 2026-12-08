package com.nexus.city.model;

public class EconomicReport {
    private final long projectedRevenue;
    private final int maintenanceCost;

    public EconomicReport(long projectedRevenue, int maintenanceCost) {
        this.projectedRevenue = projectedRevenue;
        this.maintenanceCost = maintenanceCost;
    }

    @Override
    public String toString() {
        return "EconomicReport{revenue=" + projectedRevenue + " кредитов, maintenance=" + maintenanceCost + " кредитов}";
    }
}
