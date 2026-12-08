package dungeon.item;

import dungeon.model.Hero;

public class Sword implements Item {
    @Override
    public String getName() {
        return "Меч";
    }

    @Override
    public void apply(Hero hero) {
        hero.addAttackPower(8);
        System.out.println("Экипирован меч: атака +8.");
    }
}
