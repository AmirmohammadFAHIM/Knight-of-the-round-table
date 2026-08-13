package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Lancelot extends Knight{

    public Lancelot(){
        name = "Lancelot";
        hp = 170;
        attack = 60;
        magicattack = 5;
        defense = 70;
        speed = 50;
        aClass = Class.WARRIOR;
        skills = new ArrayList<>(Arrays.asList(SKILL.SLASH , SKILL.HEAVYSTRIKE , SKILL.LIFESTEAL , SKILL.BERSERK));
    }

    @Override
    public Knight copy() {
        return new Lancelot();
    }
}
