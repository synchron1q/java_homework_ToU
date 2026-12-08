package com.nexus.city.model;

import java.util.ArrayList;
import java.util.List;
import com.nexus.city.enums.DistrictType;
import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.iterator.CityIterator;
import com.nexus.city.iterator.DistrictByTypeIterator;
import com.nexus.city.iterator.DistrictIterator;
import com.nexus.city.iterator.SecurityLevelIterator;

public class CyberCity {
    private String name;
    private List<District> districts = new ArrayList<>();

    public CyberCity(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addDistrict(District district) {
        districts.add(district);
    }

    public List<District> getDistricts() {
        return new ArrayList<>(districts);
    }

    public CityIterator<District> getDistrictIterator() {
        return new DistrictIterator(districts);
    }

    public CityIterator<District> getDistrictByTypeIterator(DistrictType type) {
        return new DistrictByTypeIterator(districts, type);
    }

    public CityIterator<District> getSecurityLevelIterator(SecurityLevel level) {
        return new SecurityLevelIterator(districts, level);
    }
}
