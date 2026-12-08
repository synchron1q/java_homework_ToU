package dungeon.item;

import dungeon.model.Hero;

public class FireSword extends ItemDecorator {
    public FireSword(Item wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return "Огненный " + wrapped.getName();
    }

    @Override
    public void apply(Hero hero) {
        super.apply(hero);
        hero.addAttackPower(7);
        System.out.println("Огненная руна добавляет еще +7 к атаке.");
    }
}
