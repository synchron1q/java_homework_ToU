package com.nexus.city.facade.managers;

import com.nexus.city.enums.SecurityLevel;
import com.nexus.city.model.District;

public class SecurityManager {
    public void reinforce(District district) {
        district.setSecurityLevel(SecurityLevel.HIGH);
        district.getInfrastructure().setHasCyberDefense(true);
    }
}
