package com.nexus.city.facade;

import java.util.ArrayList;
import java.util.List;
import com.nexus.city.enums.EmergencyType;
import com.nexus.city.enums.UpgradeType;
import com.nexus.city.exception.DistrictNotFoundException;
import com.nexus.city.facade.managers.EcologyManager;
import com.nexus.city.facade.managers.PowerGridManager;
import com.nexus.city.facade.managers.SecurityManager;
import com.nexus.city.facade.managers.TransportManager;
import com.nexus.city.model.CityStatus;
import com.nexus.city.model.CyberCity;
import com.nexus.city.model.District;
import com.nexus.city.model.EconomicReport;
import com.nexus.city.model.MaintenanceTask;

public class CityManagementFacade {
    private final CyberCity city;
    private final PowerGridManager powerGrid = new PowerGridManager();
    private final TransportManager transport = new TransportManager();
    private final SecurityManager security = new SecurityManager();
    private final EcologyManager ecology = new EcologyManager();

    public CityManagementFacade(CyberCity city) {
        this.city = city;
    }

    private District findDistrict(String name) {
        for (District d : city.getDistricts()) {
            if (d.getName().equalsIgnoreCase(name)) {
                return d;
            }
        }
        throw new DistrictNotFoundException("Район не найден: " + name);
    }

    public void optimizeCityInfrastructure() {
        for (District d : city.getDistricts()) {
            powerGrid.balanceEnergy(d);
            transport.optimizeRoads(d);
        }
        System.out.println("[Facade] Инфраструктура города " + city.getName() + " оптимизирована.");
    }

    public CityStatus getCityStatus() {
        int pop = 0;
        int energy = 0;
        List<District> list = city.getDistricts();
        for (District d : list) {
            pop += d.getPopulation();
            energy += d.getEnergyConsumption();
        }
        return new CityStatus(city.getName(), list.size(), pop, energy);
    }

    public void handleEmergency(EmergencyType type, String districtName) {
        District d = findDistrict(districtName);
        if (type == EmergencyType.POWER_OUTAGE) {
            powerGrid.balanceEnergy(d);
        } else {
            security.reinforce(d);
        }
        System.out.println("[ЧС] Ситуация " + type + " в районе " + d.getName() + " устранена.");
    }

    public EconomicReport generateEconomicReport() {
        long revenue = 0;
        int cost = 0;
        for (District d : city.getDistricts()) {
            revenue += (long) d.getPopulation() * 120L;
            cost += d.getEnergyConsumption() * 30;
        }
        return new EconomicReport(revenue, cost);
    }

    public void upgradeDistrict(String districtName, UpgradeType type) {
        District d = findDistrict(districtName);
        if (type == UpgradeType.SECURITY_BOOST) {
            security.reinforce(d);
        } else if (type == UpgradeType.POWER_GRID) {
            powerGrid.balanceEnergy(d);
        } else {
            transport.optimizeRoads(d);
        }
        System.out.println("[Upgrade] Район " + d.getName() + " улучшен (" + type + ").");
    }

    public List<MaintenanceTask> getMaintenanceTasks() {
        List<MaintenanceTask> tasks = new ArrayList<>();
        for (District d : city.getDistricts()) {
            String msg = ecology.checkAirQuality(d);
            tasks.add(new MaintenanceTask(d.getName(), msg));
        }
        return tasks;
    }
}
