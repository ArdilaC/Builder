package builder;

import java.util.ArrayList;
import java.util.List;
import model.Character;

public class CharacterBuilderImpl implements CharacterBuilder {

    private String name;
    private String race;
    private String characterClass;
    private String weapon;
    private String armor;
    private List<String> skills = new ArrayList<>();
    private String companion;
    private int level = 1;

    @Override
    public CharacterBuilder name(String name) {
        this.name = name;
        return this;
    }

    @Override
    public CharacterBuilder race(String race) {
        this.race = race;
        return this;
    }

    @Override
    public CharacterBuilder characterClass(String characterClass) {
        this.characterClass = characterClass;
        return this;
    }

    @Override
    public CharacterBuilder weapon(String weapon) {
        this.weapon = weapon;
        return this;
    }

    @Override
    public CharacterBuilder armor(String armor) {
        this.armor = armor;
        return this;
    }

    @Override
    public CharacterBuilder skill(String skill) {
        this.skills.add(skill);
        return this;
    }

    @Override
    public CharacterBuilder companion(String companion) {
        this.companion = companion;
        return this;
    }

    @Override
    public CharacterBuilder level(int level) {
        this.level = level;
        return this;
    }

    @Override
    public Character build() {

        validateRequiredFields();

        return new Character(
                name,
                race,
                characterClass,
                weapon,
                armor,
                skills,
                companion,
                level
        );
    }

    private void validateRequiredFields() {

        if (name == null || name.isBlank()) {
            throw new IllegalStateException("Name");
        }

        if (race == null || race.isBlank()) {
            throw new IllegalStateException("Race");
        }

        if (characterClass == null || characterClass.isBlank()) {
            throw new IllegalStateException("Character");
        }

        if (level < 1) {
            throw new IllegalStateException("Level");
        }
    }
}