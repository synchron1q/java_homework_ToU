package dungeon.item;

import dungeon.model.Hero;

public interface Item {
    String getName();
    void apply(Hero hero);
}
