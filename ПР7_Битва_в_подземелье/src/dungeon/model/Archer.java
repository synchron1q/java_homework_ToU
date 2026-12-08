package dungeon.model;

import dungeon.strategy.RangedAttack;

public class Archer extends Hero {
    public Archer(String name) {
        super(name, 90, 16, 3, new RangedAttack());
    }
}
