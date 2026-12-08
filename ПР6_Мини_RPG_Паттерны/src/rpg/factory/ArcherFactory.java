package rpg.factory;

import rpg.model.Archer;
import rpg.model.Character;

public class ArcherFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Archer(name);
    }
}
