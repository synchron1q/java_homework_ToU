package rpg.strategy;

import rpg.model.Character;

public interface AttackStrategy {
    void attack(Character attacker, Character enemy);
}
