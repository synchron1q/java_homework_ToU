package rpg.model;

import rpg.strategy.HammerAttack;

public class Paladin extends Character {
    public Paladin(String name) {
        super(name, 120, new HammerAttack());
    }
}
