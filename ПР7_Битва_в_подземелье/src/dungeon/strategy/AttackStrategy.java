package dungeon.strategy;

import dungeon.model.Hero;
import dungeon.model.Monster;

public interface AttackStrategy {
    int attack(Hero hero, Monster monster);
}
