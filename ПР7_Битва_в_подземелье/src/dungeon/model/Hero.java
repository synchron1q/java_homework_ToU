package dungeon.model;

import java.util.ArrayList;
import java.util.List;
import dungeon.exception.InventoryFullException;
import dungeon.exception.LowHealthException;
import dungeon.item.Item;
import dungeon.observer.HeroObserver;
import dungeon.strategy.AttackStrategy;

public abstract class Hero {
    private String name;
    private int hp;
    private int attackPower;
    private int defense;
    private AttackStrategy attackStrategy;
    private List<Item> backpack = new ArrayList<>();
    private int maxItems = 3;
    private List<HeroObserver> observers = new ArrayList<>();

    public Hero(String name, int hp, int attackPower, int defense, AttackStrategy strategy) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        this.defense = defense;
        this.attackStrategy = strategy;
    }

    public void addObserver(HeroObserver observer) {
        observers.add(observer);
    }

    private void notifyAllObservers(String reason) {
        for (HeroObserver observer : observers) {
            observer.onStatsChanged(this, reason);
        }
    }

    public void addItem(Item item) throws InventoryFullException {
        if (backpack.size() >= maxItems) {
            throw new InventoryFullException("Рюкзак переполнен (макс. " + maxItems + "), предмет " + item.getName() + " не поместился.");
        }
        backpack.add(item);
        System.out.println("В рюкзак добавлен предмет: " + item.getName());
    }

    public boolean useFirstItem() {
        if (backpack.isEmpty()) {
            System.out.println("Рюкзак пуст.");
            return false;
        }
        Item item = backpack.remove(0);
        item.apply(this);
        return true;
    }

    public void attackMonster(Monster monster) {
        attackStrategy.attack(this, monster);
    }

    public void takeDamage(int rawDamage) throws LowHealthException {
        int actual = Math.max(1, rawDamage - defense);
        hp = Math.max(0, hp - actual);
        notifyAllObservers("Получен урон " + actual);
        if (hp <= 0) {
            throw new LowHealthException(name + " потерял все здоровье.");
        }
    }

    public void heal(int amount) {
        hp += amount;
        notifyAllObservers("Лечение +" + amount);
    }

    public void addAttackPower(int delta) {
        attackPower += delta;
        notifyAllObservers("Усиление атаки +" + delta);
    }

    public void addDefense(int delta) {
        defense += delta;
        notifyAllObservers("Усиление защиты +" + delta);
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getAttackPower() {
        return attackPower;
    }

    public int getDefense() {
        return defense;
    }

    public List<Item> getBackpack() {
        return backpack;
    }
}
