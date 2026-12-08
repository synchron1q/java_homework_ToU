package dungeon.strategy;

import dungeon.model.Hero;
import dungeon.model.Monster;

public class MagicAttack implements AttackStrategy {
    @Override
    public int attack(Hero hero, Monster monster) {
        int dmg = hero.getAttackPower() + 10;
        monster.takeDamage(dmg);
        System.out.println(hero.getName() + " кастует заклинание: " + dmg + " урона.");
        return dmg;
    }
}
