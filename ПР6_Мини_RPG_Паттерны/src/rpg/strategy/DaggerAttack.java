package rpg.strategy;

import rpg.model.Character;

public class DaggerAttack implements AttackStrategy {
    @Override
    public void attack(Character attacker, Character enemy) {
        int damage = 14;
        enemy.takeDamage(damage);
        attacker.notifyObservers(attacker.getName() + " нанес быстрый удар кинжалом на " + damage + " урона.");
    }
}
