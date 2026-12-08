package dungeon.item;

import dungeon.model.Hero;

public class GreaterPotion extends ItemDecorator {
    public GreaterPotion(Item wrapped) {
        super(wrapped);
    }

    @Override
    public String getName() {
        return "Усиленное " + wrapped.getName();
    }

    @Override
    public void apply(Hero hero) {
        super.apply(hero);
        hero.heal(15);
        System.out.println("Эффект усиления: дополнительно восстановлено +15 HP.");
    }
}
