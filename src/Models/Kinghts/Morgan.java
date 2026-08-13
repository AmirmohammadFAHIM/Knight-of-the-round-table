package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Morgan extends Knight{
    public Morgan(){
        name = "Morgan";
        hp = 120 ;
        attack = 10;
        magicattack = 45;
        defense = 35;
        speed = 60;
        aClass = Class.MAGE;
        skills = new ArrayList<>(Arrays.asList(SKILL.FIREBALL , SKILL.LIGHTNINGSTRIKE , SKILL.ARCANESURGE , SKILL.SILENCE));
    }

    @Override
    public Knight copy() {
        return new Morgan();
    }
}
