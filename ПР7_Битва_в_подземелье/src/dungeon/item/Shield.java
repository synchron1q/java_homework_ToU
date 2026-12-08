package dungeon.item;

import dungeon.model.Hero;

public class Shield implements Item {
    @Override
    public String getName() {
        return "Щит";
    }

    @Override
    public void apply(Hero hero) {
        hero.addDefense(5);
        System.out.println("Поднят щит: защита +5.");
    }
}
