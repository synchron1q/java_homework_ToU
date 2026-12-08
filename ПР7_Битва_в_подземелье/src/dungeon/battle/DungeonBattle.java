package dungeon.battle;

import java.util.Scanner;
import dungeon.exception.DragonFireException;
import dungeon.exception.LowHealthException;
import dungeon.model.Hero;
import dungeon.model.Monster;

public class DungeonBattle extends BattleTemplate {
    @Override
    protected void onBattleStart(Hero hero, Monster monster) {
        System.out.println("В комнате вас ждет " + monster.getName() + " (HP=" + monster.getHp() + ")!");
    }

    @Override
    protected boolean heroTurn(Hero hero, Monster monster, Scanner scanner) {
        System.out.println("> Выберите действие: 1. Атаковать  2. Использовать предмет  3. Убежать");
        String line = scanner.hasNextLine() ? scanner.nextLine().trim() : "1";
        System.out.println("Выбор: " + line);
        if ("2".equals(line)) {
            hero.useFirstItem();
        } else if ("3".equals(line)) {
            System.out.println(hero.getName() + " отступает из комнаты.");
            return true;
        } else {
            hero.attackMonster(monster);
        }
        System.out.println("HP монстра " + monster.getName() + ": " + monster.getHp());
        return false;
    }

    @Override
    protected void monsterTurn(Hero hero, Monster monster) {
        try {
            monster.attack(hero);
        } catch (DragonFireException e) {
            System.out.println("[ОСОБАЯ АТАКА] " + e.getMessage());
            try {
                hero.takeDamage(24);
            } catch (LowHealthException ex) {
                System.out.println("[КРИТИЧЕСКОЕ ЗДОРОВЬЕ] " + ex.getMessage());
            }
        } catch (LowHealthException e) {
            System.out.println("[КРИТИЧЕСКОЕ ЗДОРОВЬЕ] " + e.getMessage());
        }
    }

    @Override
    protected boolean checkHeroAlive(Hero hero) {
        return hero.getHp() > 0;
    }
}
