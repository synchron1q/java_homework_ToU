package dungeon.item;

import dungeon.model.Hero;

public abstract class ItemDecorator implements Item {
    protected Item wrapped;

    public ItemDecorator(Item wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void apply(Hero hero) {
        wrapped.apply(hero);
    }
}
