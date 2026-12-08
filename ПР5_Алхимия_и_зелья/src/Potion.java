public class Potion {
    private String name;
    private int strengthBonus;
    private int intelligenceBonus;

    public Potion(String name, int strengthBonus, int intelligenceBonus) {
        this.name = name;
        this.strengthBonus = strengthBonus;
        this.intelligenceBonus = intelligenceBonus;
    }

    public String getName() {
        return name;
    }

    public void apply(Hero hero) {
        System.out.println("Применяем " + name + "...");
        hero.setStrength(hero.getStrength() + strengthBonus);
        hero.setIntelligence(hero.getIntelligence() + intelligenceBonus);
        System.out.println(
            "Новые характеристики героя: сила = " + hero.getStrength() +
            ", интеллект = " + hero.getIntelligence()
        );
    }
}
