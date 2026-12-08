package rpg;

import java.util.Random;
import java.util.Scanner;
import rpg.factory.ArcherFactory;
import rpg.factory.CharacterFactory;
import rpg.factory.MageFactory;
import rpg.factory.PaladinFactory;
import rpg.factory.RogueFactory;
import rpg.factory.WarriorFactory;
import rpg.model.Character;
import rpg.observer.BattleLog;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Добро пожаловать в мини-RPG!");
        System.out.println("Выберите героя: 1 - Воин, 2 - Маг, 3 - Лучник, 4 - Разбойник, 5 - Паладин");

        int pick = scanner.hasNextLine() ? Integer.parseInt(scanner.nextLine().trim()) : 1;
        System.out.println(pick);
        System.out.print("Введите имя героя: ");
        String heroName = scanner.hasNextLine() ? scanner.nextLine().trim() : "Герой";
        System.out.println(heroName);

        CharacterFactory[] factories = {
            new WarriorFactory(),
            new MageFactory(),
            new ArcherFactory(),
            new RogueFactory(),
            new PaladinFactory()
        };
        CharacterFactory factory = factories[Math.max(0, Math.min(4, pick - 1))];
        Character hero = factory.createCharacter(heroName);

        Random random = new Random(15);
        CharacterFactory enemyFactory = factories[random.nextInt(factories.length)];
        Character enemy = enemyFactory.createCharacter("Злобный Маг");

        BattleLog log = new BattleLog();
        hero.addObserver(log);
        enemy.addObserver(log);

        System.out.println(
            "Бой начинается: " + hero.getName() + " [HP=" + hero.getHealth() +
            "] VS " + enemy.getName() + " [HP=" + enemy.getHealth() + "]"
        );

        while (hero.isAlive() && enemy.isAlive()) {
            if (random.nextBoolean()) {
                hero.performAttack(enemy);
            } else {
                enemy.performAttack(hero);
            }
            System.out.println(
                hero.getName() + " [HP=" + hero.getHealth() + "] | " +
                enemy.getName() + " [HP=" + enemy.getHealth() + "]"
            );
        }

        String winner = hero.isAlive() ? hero.getName() : enemy.getName();
        System.out.println("Победитель: " + winner);
    }
}
