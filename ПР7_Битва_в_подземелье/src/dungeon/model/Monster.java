package dungeon.model;

import dungeon.exception.DragonFireException;
import dungeon.exception.LowHealthException;

public abstract class Monster {
    protected String name;
    protected int hp;
    protected int damage;

    public Monster(String name, int hp, int damage) {
        this.name = name;
        this.hp = hp;
        this.damage = damage;
    }

    public void attack(Hero hero) throws LowHealthException, DragonFireException {
        System.out.println(name + " наносит удар!");
        hero.takeDamage(damage);
    }

    public void takeDamage(int dmg) {
        hp = Math.max(0, hp - dmg);
    }

    public boolean isAlive() {
        return hp > 0;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }
}
