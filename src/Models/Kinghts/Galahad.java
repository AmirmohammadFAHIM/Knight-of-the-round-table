package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Galahad extends Knight{

    public Galahad(){
        name = "Galahad";
        hp = 150;
        attack = 20;
        magicattack = 25;
        defense = 40;
        speed = 70;
        aClass = Class.HEALER;
        skills = new ArrayList<>(Arrays.asList(SKILL.HEAL , SKILL.GROUPHEAL , SKILL.REVIVE , SKILL.CLEANSE));
    }

    @Override
    public Knight copy() {
        return new Galahad();
    }
}
