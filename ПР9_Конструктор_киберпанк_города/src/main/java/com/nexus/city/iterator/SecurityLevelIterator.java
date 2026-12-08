package com.nexus.city.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.model.District;

public class SecurityLevelIterator implements CityIterator<District> {
    private final List<District> filtered = new ArrayList<>();
    private int index = 0;

    public SecurityLevelIterator(List<District> districts, SecurityLevel targetLevel) {
        for (District d : districts) {
            if (d.getSecurityLevel() == targetLevel) {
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
            throw new NoSuchElementException("Нет районов с данным уровнем безопасности.");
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
