package com.nexus.city.model;

import com.nexus.city.enums.BuildingType;

public class CorpHeadquarters extends Building {
    public CorpHeadquarters(String name) {
        super(name, BuildingType.CORP_HEADQUARTERS, 90, 500);
    }
}
