package rpg.strategy;

import rpg.model.Character;

public class HammerAttack implements AttackStrategy {
    @Override
    public void attack(Character attacker, Character enemy) {
        int damage = 18;
        enemy.takeDamage(damage);
        attacker.notifyObservers(attacker.getName() + " сокрушил врага молотом на " + damage + " урона.");
    }
}
