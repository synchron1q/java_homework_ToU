package dungeon.model;

import dungeon.strategy.MagicAttack;

public class Mage extends Hero {
    public Mage(String name) {
        super(name, 80, 22, 2, new MagicAttack());
    }
}
