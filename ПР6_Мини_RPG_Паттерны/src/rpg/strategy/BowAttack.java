package rpg.strategy;

import java.util.Random;
import rpg.model.Character;

public class BowAttack implements AttackStrategy {
    private Random random = new Random(7);

    @Override
    public void attack(Character attacker, Character enemy) {
        int damage = random.nextInt(100) < 30 ? 20 : 12;
        enemy.takeDamage(damage);
        attacker.notifyObservers(attacker.getName() + " выстрелил из лука на " + damage + " урона.");
    }
}
