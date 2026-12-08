package com.nexus.city;

import com.nexus.city.builder.EliteDistrictBuilder;
import com.nexus.city.builder.IndustrialDistrictBuilder;
import com.nexus.city.builder.SlumsDistrictBuilder;
import com.nexus.city.enums.DistrictType;
import com.nexus.city.enums.EmergencyType;
import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.enums.UpgradeType;
import com.nexus.city.exception.DistrictNotFoundException;
import com.nexus.city.facade.CityManagementFacade;
import com.nexus.city.iterator.CityIterator;
import com.nexus.city.model.CityStatus;
import com.nexus.city.model.CorpHeadquarters;
import com.nexus.city.model.CyberCity;
import com.nexus.city.model.District;
import com.nexus.city.model.Factory;
import com.nexus.city.model.MaintenanceTask;
import com.nexus.city.model.ResidentialBlock;
import com.nexus.city.model.Skyscraper;

public class CyberCityDemo {
    public static void main(String[] args) {
        District industrial = new IndustrialDistrictBuilder()
            .setName("Sector-7")
            .setPopulation(50000)
            .addBuilding(new Factory("Nexus Plant"))
            .setSecurityLevel(SecurityLevel.MEDIUM)
            .build();

        District elite = new EliteDistrictBuilder()
            .setName("Arasaka Plaza")
            .setPopulation(25000)
            .addBuilding(new CorpHeadquarters("Nexus Tower"))
            .addBuilding(new Skyscraper("Aether Spire"))
            .build();

        District slums = new SlumsDistrictBuilder()
            .setName("Lower Docks")
            .setPopulation(85000)
            .addBuilding(new ResidentialBlock("Block-42"))
            .build();

        CyberCity city = new CyberCity("NeoTokyo");
        city.addDistrict(industrial);
        city.addDistrict(elite);

        System.out.println("=== Все районы (и безопасная модификация во время обхода) ===");
        CityIterator<District> iterator = city.getDistrictIterator();
        city.addDistrict(slums);
        while (iterator.hasNext()) {
            System.out.println(iterator.next().getInfo());
        }

        System.out.println("\n=== Фильтр по типу CORPORATE_ELITE ===");
        CityIterator<District> eliteIt = city.getDistrictByTypeIterator(DistrictType.CORPORATE_ELITE);
        while (eliteIt.hasNext()) {
            System.out.println(eliteIt.next().getInfo());
        }

        System.out.println("\n=== Управление через Facade ===");
        CityManagementFacade facade = new CityManagementFacade(city);
        facade.optimizeCityInfrastructure();
        CityStatus status = facade.getCityStatus();
        System.out.println(status);
        System.out.println(facade.generateEconomicReport());

        facade.handleEmergency(EmergencyType.CYBER_ATTACK, "Sector-7");
        facade.upgradeDistrict("Lower Docks", UpgradeType.SECURITY_BOOST);

        for (MaintenanceTask task : facade.getMaintenanceTasks()) {
            System.out.println("[ТО] " + task);
        }

        try {
            facade.upgradeDistrict("Unknown-99", UpgradeType.POWER_GRID);
        } catch (DistrictNotFoundException e) {
            System.out.println("[Ошибка перехвачена] " + e.getMessage());
        }
    }
}
