package dungeon.strategy;

import dungeon.model.Hero;
import dungeon.model.Monster;

public class MeleeAttack implements AttackStrategy {
    @Override
    public int attack(Hero hero, Monster monster) {
        int dmg = hero.getAttackPower() + 6;
        monster.takeDamage(dmg);
        System.out.println(hero.getName() + " наносит удар мечом: " + dmg + " урона.");
        return dmg;
    }
}
