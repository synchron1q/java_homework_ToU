package rpg.factory;

import rpg.model.Character;
import rpg.model.Warrior;

public class WarriorFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Warrior(name);
    }
}
