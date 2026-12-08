package dungeon;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import dungeon.battle.DungeonBattle;
import dungeon.exception.InventoryFullException;
import dungeon.factory.GameFactory;
import dungeon.model.Dragon;
import dungeon.model.Goblin;
import dungeon.model.Hero;
import dungeon.model.Monster;
import dungeon.model.Skeleton;
import dungeon.observer.BattleUiObserver;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hero hero = GameFactory.createHero("warrior", "Артур");
        hero.addObserver(new BattleUiObserver());

        System.out.println("Вы входите в подземелье как " + hero.getName() + "...");
        for (int i = 0; i < 4; i++) {
            try {
                hero.addItem(GameFactory.createRandomItem(i));
            } catch (InventoryFullException e) {
                System.out.println("[ИСКЛЮЧЕНИЕ ИНВЕНТАРЯ] " + e.getMessage());
            }
        }

        List<Monster> monsters = new ArrayList<>();
        monsters.add(new Goblin());
        monsters.add(new Skeleton());
        monsters.add(new Dragon());

        Map<String, Integer> leaderboard = new HashMap<>();
        leaderboard.put("Артур", 0);

        DungeonBattle battle = new DungeonBattle();
        Iterator<Monster> iterator = monsters.iterator();
        while (iterator.hasNext() && hero.getHp() > 0) {
            Monster current = iterator.next();
            boolean won = battle.fight(hero, current, scanner);
            if (won) {
                leaderboard.put(hero.getName(), leaderboard.get(hero.getName()) + 1);
                System.out.println("Монстр " + current.getName() + " побежден!");
            } else {
                System.out.println("Бой с " + current.getName() + " не принес победы.");
                break;
            }
        }

        System.out.println("Рейтинг игроков (имя -> победы): " + leaderboard);
    }
}
