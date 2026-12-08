import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Алхимик", 10, 8);
        System.out.println(
            "Герой создан: сила = " + hero.getStrength() +
            ", интеллект = " + hero.getIntelligence()
        );

        ArrayList<Potion> potions = new ArrayList<>();
        potions.add(new Potion("Зелье силы", 5, 0));
        potions.add(new Potion("Зелье разума", 0, 5));
        potions.add(new Potion("Эликсир мудрости", 3, 3));
        potions.add(new Potion("Зелье яда", -10, -5));

        for (Potion potion : potions) {
            potion.apply(hero);
        }
    }
}
