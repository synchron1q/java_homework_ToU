package com.nexus.city.iterator;

public interface CityIterator<T> {
    boolean hasNext();
    T next();
    void reset();
    T current();
}
