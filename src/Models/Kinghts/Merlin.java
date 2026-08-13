package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;

import java.util.ArrayList;
import java.util.Arrays;

public class Merlin extends Knight{

    public Merlin(){
        this.name = "Merlin";
        this.hp = 130;
        this.attack = 5;
        this.defense = 40;
        this.magicattack = 55;
        this.speed = 55;
        this.aClass = Class.MAGE;
        this.skills = new ArrayList<SKILL>(Arrays.asList(SKILL.FIREBALL, SKILL.LIGHTNINGSTRIKE , SKILL.ICEBLAST , SKILL.ARCANESURGE));
    }

    @Override
    public Knight copy() {
        return new Merlin();
    }
}
