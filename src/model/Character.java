package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Character {

    private final String name;
    private final String race;
    private final String characterClass;
    private final String weapon;
    private final String armor;
    private final List<String> skills;
    private final String companion;
    private final int level;

    public Character(
            String name,
            String race,
            String characterClass,
            String weapon,
            String armor,
            List<String> skills,
            String companion,
            int level) {

        this.name = name;
        this.race = race;
        this.characterClass = characterClass;
        this.weapon = weapon;
        this.armor = armor;
        this.skills = Collections.unmodifiableList(
                new ArrayList<>(skills)
        );
        this.companion = companion;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public String getRace() {
        return race;
    }

    public String getCharacterClass() {
        return characterClass;
    }

    public String getWeapon() {
        return weapon;
    }

    public String getArmor() {
        return armor;
    }

    public List<String> getSkills() {
        return skills;
    }

    public String getCompanion() {
        return companion;
    }

    public int getLevel() {
        return level;
    }

    @Override
    public String toString() {

        StringBuilder sheet = new StringBuilder();

        sheet.append("\nCharacter Sheet\n");

        sheet.append("Name: ").append(name).append("\n");
        sheet.append("Race: ").append(race).append("\n");
        sheet.append("Class: ").append(characterClass).append("\n");
        sheet.append("Level: ").append(level).append("\n");

        if (weapon != null && !weapon.isBlank()) {
            sheet.append("Weapon: ").append(weapon).append("\n");
        }

        if (armor != null && !armor.isBlank()) {
            sheet.append("Armor: ").append(armor).append("\n");
        }

        if (!skills.isEmpty()) {
            sheet.append("Skills: ").append(String.join(", ", skills)).append("\n");
        }

        if (companion != null && !companion.isBlank()) {
            sheet.append("Companion: ").append(companion).append("\n");
        }

        sheet.append("\n");

        return sheet.toString();
    }
}