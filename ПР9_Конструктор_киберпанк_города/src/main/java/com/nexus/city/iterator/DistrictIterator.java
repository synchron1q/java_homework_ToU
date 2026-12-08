package com.nexus.city.iterator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import com.nexus.city.model.District;

public class DistrictIterator implements CityIterator<District> {
    private final List<District> snapshot;
    private int index = 0;

    public DistrictIterator(List<District> districts) {
        this.snapshot = new ArrayList<>(districts);
    }

    @Override
    public boolean hasNext() {
        return index < snapshot.size();
    }

    @Override
    public District next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Больше нет районов.");
        }
        return snapshot.get(index++);
    }

    @Override
    public void reset() {
        index = 0;
    }

    @Override
    public District current() {
        if (index == 0 || index > snapshot.size()) {
            return null;
        }
        return snapshot.get(index - 1);
    }
}
