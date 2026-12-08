package dungeon.model;

import dungeon.strategy.MeleeAttack;

public class Warrior extends Hero {
    public Warrior(String name) {
        super(name, 100, 18, 4, new MeleeAttack());
    }
}
