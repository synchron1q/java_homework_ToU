package rpg.model;

import java.util.ArrayList;
import java.util.List;
import rpg.observer.GameObserver;
import rpg.strategy.AttackStrategy;

public abstract class Character {
    protected String name;
    protected int health;
    protected AttackStrategy attackStrategy;
    private List<GameObserver> observers = new ArrayList<>();

    public Character(String name, int health, AttackStrategy attackStrategy) {
        this.name = name;
        this.health = health;
        this.attackStrategy = attackStrategy;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void performAttack(Character enemy) {
        if (isAlive() && enemy.isAlive()) {
            attackStrategy.attack(this, enemy);
            if (!enemy.isAlive()) {
                notifyObservers(enemy.getName() + " погиб.");
            }
            if (!isAlive()) {
                notifyObservers(name + " погиб.");
            }
        }
    }

    public void takeDamage(int damage) {
        health = Math.max(0, health - damage);
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String event) {
        for (GameObserver observer : observers) {
            observer.onEvent(event);
        }
    }
}
