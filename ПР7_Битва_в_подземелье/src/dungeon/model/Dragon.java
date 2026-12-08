package dungeon.model;

import dungeon.exception.DragonFireException;
import dungeon.exception.LowHealthException;

public class Dragon extends Monster {
    private int turnCounter = 0;

    public Dragon() {
        super("Dragon", 85, 18);
    }

    @Override
    public void attack(Hero hero) throws LowHealthException, DragonFireException {
        turnCounter++;
        if (turnCounter % 2 == 1) {
            throw new DragonFireException("Дракон обрушивает огненное дыхание на героя!");
        }
        super.attack(hero);
    }
}
