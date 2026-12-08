package rpg.factory;

import rpg.model.Character;
import rpg.model.Paladin;

public class PaladinFactory extends CharacterFactory {
    @Override
    public Character createCharacter(String name) {
        return new Paladin(name);
    }
}
