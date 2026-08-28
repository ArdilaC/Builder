package main;

import builder.CharacterBuilder;
import builder.CharacterBuilderImpl;
import model.Character;
import template.CharacterTemplates;

public class Main {

    public static void main(String[] args) {

        
        CharacterBuilder equippedBuilder = new CharacterBuilderImpl();

        Character fullyEquipped = equippedBuilder
                .name("Legolas")
                .race("Elf")
                .characterClass("Druid")
                .weapon("Wand")
                .armor("Cloth")
                .skill("Magical attacks")
                .skill("Spells")
                .skill("Power Strike")
                .companion("Dog")
                .level(10)
                .build();

        
        CharacterBuilder minimumBuilder = new CharacterBuilderImpl();

        Character minimumCharacter = minimumBuilder
                .name("Pheredon")
                .race("Dranei")
                .characterClass("Warrior")
                .build();

        
        CharacterTemplates templates = new CharacterTemplates();

        Character predefinedCharacter = templates.warriorDefault();

        
        System.out.println(fullyEquipped);
        System.out.println(minimumCharacter);
        System.out.println(predefinedCharacter);
    }
}