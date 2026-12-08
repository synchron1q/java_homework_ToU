package dungeon.item;

import dungeon.model.Hero;

public class Potion implements Item {
    @Override
    public String getName() {
        return "Зелье лечения";
    }

    @Override
    public void apply(Hero hero) {
        hero.heal(20);
        System.out.println("Вы выпиваете зелье. HP увеличено на 20.");
    }
}
