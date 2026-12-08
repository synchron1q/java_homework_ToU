package dungeon.battle;

import java.util.Scanner;
import dungeon.model.Hero;
import dungeon.model.Monster;

public abstract class BattleTemplate {
    public final boolean fight(Hero hero, Monster monster, Scanner scanner) {
        onBattleStart(hero, monster);
        while (hero.getHp() > 0 && monster.isAlive()) {
            boolean fled = heroTurn(hero, monster, scanner);
            if (fled) {
                return false;
            }
            if (!monster.isAlive()) {
                break;
            }
            monsterTurn(hero, monster);
            if (!checkHeroAlive(hero)) {
                return false;
            }
        }
        return monster.isAlive() ? false : true;
    }

    protected abstract void onBattleStart(Hero hero, Monster monster);
    protected abstract boolean heroTurn(Hero hero, Monster monster, Scanner scanner);
    protected abstract void monsterTurn(Hero hero, Monster monster);
    protected abstract boolean checkHeroAlive(Hero hero);
}
