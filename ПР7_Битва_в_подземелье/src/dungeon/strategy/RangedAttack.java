package dungeon.strategy;

import dungeon.model.Hero;
import dungeon.model.Monster;

public class RangedAttack implements AttackStrategy {
    @Override
    public int attack(Hero hero, Monster monster) {
        int dmg = hero.getAttackPower() + 4;
        monster.takeDamage(dmg);
        System.out.println(hero.getName() + " выпускает точную стрелу: " + dmg + " урона.");
        return dmg;
    }
}
