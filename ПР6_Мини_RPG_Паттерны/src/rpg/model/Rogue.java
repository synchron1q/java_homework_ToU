package rpg.model;

import rpg.strategy.DaggerAttack;

public class Rogue extends Character {
    public Rogue(String name) {
        super(name, 85, new DaggerAttack());
    }
}
