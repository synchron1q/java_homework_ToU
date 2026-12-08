package rpg.factory;

import rpg.model.Character;
import rpg.model.Mage;

public class MageFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Mage(name);
    }
}
