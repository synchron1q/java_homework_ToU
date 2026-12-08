package dungeon.factory;

import java.util.Random;
import dungeon.item.FireSword;
import dungeon.item.GreaterPotion;
import dungeon.item.Item;
import dungeon.item.Potion;
import dungeon.item.Shield;
import dungeon.item.Sword;
import dungeon.model.Archer;
import dungeon.model.Dragon;
import dungeon.model.Goblin;
import dungeon.model.Hero;
import dungeon.model.Mage;
import dungeon.model.Monster;
import dungeon.model.Skeleton;
import dungeon.model.Warrior;

public class GameFactory {
    private static final Random RANDOM = new Random(42);

    public static Hero createHero(String type, String name) {
        switch (type.toLowerCase()) {
            case "mage":
                return new Mage(name);
            case "archer":
                return new Archer(name);
            default:
                return new Warrior(name);
        }
    }

    public static Monster createRandomMonster() {
        int r = RANDOM.nextInt(3);
        if (r == 0) {
            return new Goblin();
        }
        if (r == 1) {
            return new Skeleton();
        }
        return new Dragon();
    }

    public static Item createRandomItem(int variant) {
        if (variant % 3 == 0) {
            return new GreaterPotion(new Potion());
        }
        if (variant % 3 == 1) {
            return new FireSword(new Sword());
        }
        return new Shield();
    }
}
