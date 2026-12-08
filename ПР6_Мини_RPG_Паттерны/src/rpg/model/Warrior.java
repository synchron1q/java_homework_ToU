package rpg.model;

import rpg.strategy.MeleeAttack;

public class Warrior extends Character {
    public Warrior(String name) {
        super(name, 110, new MeleeAttack());
    }
}
