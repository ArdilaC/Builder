package template;

import builder.CharacterBuilder;
import builder.CharacterBuilderImpl;
import model.Character;

public class CharacterTemplates {

    public Character warriorDefault() {

        CharacterBuilder builder = new CharacterBuilderImpl();

        return builder
                .name("Batiman")
                .race("Orc")
                .characterClass("Warrior")
                .weapon("Battle sword")
                .armor("Plate")
                .skill("Sword Mastery")
                .skill("Shield Defense")
                .level(5)
                .build();
    }

    public Character mageDefault() {

        CharacterBuilder builder = new CharacterBuilderImpl();

        return builder
                .name("Goku")
                .race("Human")
                .characterClass("Mage")
                .weapon("Magic spells")
                .skill("Fireball")
                .skill("Teleportation")
                .skill("Healing")
                .level(5)
                .build();
    }

    public Character archerDefault() {

        CharacterBuilder builder = new CharacterBuilderImpl();

        return builder
                .name("Starmanito")
                .race("gnome")
                .characterClass("Runemaster")
                .weapon("Wand")
                .armor("Leather")
                .skill("Precise")
                .skill("Frostbolt")
                .level(3)
                .build();
    }
}