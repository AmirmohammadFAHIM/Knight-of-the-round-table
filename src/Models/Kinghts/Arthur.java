package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Arthur extends Knight{

    public Arthur(){
        name = "Arthur";
        hp = 200;
        attack = 50;
        magicattack = 15;
        defense = 60;
        speed = 30;
        aClass = Class.COMMANDER;
        skills = new ArrayList<>(Arrays.asList(SKILL.SHIELDBASH , SKILL.FORTIFY , SKILL.ARMORBREAK , SKILL.RALLY));
    }

    @Override
    public Knight copy() {
        return new Arthur();
    }
}
