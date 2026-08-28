package builder;

import model.Character;

public interface CharacterBuilder {

    CharacterBuilder name(String name);

    CharacterBuilder race(String race);

    CharacterBuilder characterClass(String characterClass);

    CharacterBuilder weapon(String weapon);

    CharacterBuilder armor(String armor);

    CharacterBuilder skill(String skill);

    CharacterBuilder companion(String companion);

    CharacterBuilder level(int level);

    Character build();
}