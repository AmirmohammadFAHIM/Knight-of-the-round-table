package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Mordred extends Knight{

    public Mordred(){
        name = "Mordred";
        hp = 180;
        attack = 40;
        magicattack = 20;
        defense = 50;
        speed = 35;
        aClass = Class.COMMANDER;
        skills = new ArrayList<>(Arrays.asList(SKILL.SHIELDBASH, SKILL.STRIKECOMMAND , SKILL.ARMORBREAK , SKILL.RALLY));
    }

    @Override
    public Knight copy() {
        return new Mordred();
    }
}
