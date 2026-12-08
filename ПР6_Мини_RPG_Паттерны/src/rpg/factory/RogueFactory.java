package rpg.factory;

import rpg.model.Character;
import rpg.model.Rogue;

public class RogueFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Rogue(name);
    }
}
