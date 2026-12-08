package rpg.factory;

import rpg.model.Character;

public abstract class CharacterFactory {
    public abstract Character createCharacter(String name);
}
