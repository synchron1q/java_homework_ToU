package com.nexus.city.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import com.nexus.city.enums.DistrictType;
import com.nexus.city.model.District;

public class DistrictByTypeIterator implements CityIterator<District> {
    private final List<District> filtered = new ArrayList<>();
    private int index = 0;

    public DistrictByTypeIterator(List<District> districts, DistrictType targetType) {
        for (District d : districts) {
            if (d.getType() == targetType) {
                filtered.add(d);
            }
        }
    }

    @Override
    public boolean hasNext() {
        return index < filtered.size();
    }

    @Override
    public District next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Нет районов выбранного типа.");
        }
        return filtered.get(index++);
    }

    @Override
    public void reset() {
        index = 0;
    }

    @Override
    public District current() {
        if (index == 0 || index > filtered.size()) {
            return null;
        }
        return filtered.get(index - 1);
    }
}
