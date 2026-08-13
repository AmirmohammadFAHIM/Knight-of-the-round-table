package Enums;

import Helper.Result;
import Models.Kinghts.Knight;

import java.util.ArrayList;

public enum SKILL {

    SHIELDBASH(3 , true , true){
        @Override
        public String doskill(Knight knight , Knight target) {

            StringBuilder output = new StringBuilder();
            output.append(knight.damage(target, SHIELDBASH).message );
            output.append(knight.stun(target));
            /*Result result = knight.damage(target , SHIELDBASH);
            String[] parts = result.message.split("\n");
            output.append(parts[0]).append(knight.stun(target));
            if(target.isIsdead()) output.append("\n").append(parts[1]);*/
            return output.toString();
        }

        @Override
        public String toString() {
            return "shield bash";
        }
    },

    FORTIFY(1 , false , false){
        @Override
        public String doskill(Knight knight, Knight target) {
            knight.buff(knight , 120, "defense");
            if(!knight.teammate.isIsdead()) knight.buff(knight.teammate , 120, "defense");
            return "team's defense buffed by 20%";
        }
    },

    ARMORBREAK(2 , false , true){
        @Override
        public String doskill(Knight knight, Knight target) {
           if(!target.isIsdead()) knight.buff(target , 85, "defense");
           if(!target.teammate.isIsdead()) knight.buff(target.teammate , 85, "defense");
            return "enemy's defense nerfed by 15%";
            
        }

        @Override
        public String toString() {
            return "armor break";
        }
    },

    RALLY(4 , false , false){
        @Override
        public String doskill(Knight knight, Knight target) {
                knight.heal(knight , 0.2 , RALLY);
               if(!knight.teammate.isIsdead()) knight.heal(knight.teammate, 0.2 , RALLY);
                return "team got healed by 20%";
        }
    },

    STRIKECOMMAND(5 , false , true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.multitarget(target , STRIKECOMMAND);
        }

        @Override
        public String toString() {
            return "strike command";
        }
    },

    SLASH(2 , true , true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.damage(target , SLASH).message;
        }
    },

    HEAVYSTRIKE(4 , true ,true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.damage(target , HEAVYSTRIKE).message;
        }

        @Override
        public String toString() {
            return "heavy strike";
        }
    },

    LIFESTEAL(3 , true ,true){
        @Override
        public String doskill(Knight knight, Knight target) {
            StringBuilder output = new StringBuilder();
            output.append(knight.damage(target , LIFESTEAL).message);
            output.append(knight.buff(target , 80, "attack"));
            return output.toString();
        }

        @Override
        public String toString() {
            return "life steal";
        }
    },

    BERSERK(3 , true , false){
        @Override
        public String doskill(Knight knight, Knight target) {
            StringBuilder output = new StringBuilder();
            output.append(knight.heal(target, -0.2 , BERSERK));
            output.append(knight.buff(target , 160, "attack"));
            return output.toString();
        }
    },

    HEAL(2 , true , false){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.heal(target , 0.4 , HEAL);
        }
    },

    GROUPHEAL(5 , false , false){
        @Override
        public String doskill(Knight knight, Knight target) {
            knight.heal(knight , 0.2 , GROUPHEAL);
            if(!knight.teammate.isIsdead()) knight.heal(knight.teammate , 0.2 , GROUPHEAL);
            return "team got healed by 20%";
        }

        @Override
        public String toString() {
            return "group heal";
        }
    },

    REVIVE(4 , true ,false){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.heal(target , 0.1 , REVIVE);
        }
    },

    CLEANSE(3 , false , false){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.buff(target , 0 , "clean");
        }
    },

    FIREBALL(2 , true ,true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.damage(target , FIREBALL).message;
        }
    },

    LIGHTNINGSTRIKE(4 , false , true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.multitarget(target , LIGHTNINGSTRIKE);
        }

        @Override
        public String toString() {
            return "lightning strike";
        }
    },

    ARCANESURGE(3 , true ,false){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.buff(target , 130, "magic attack");
        }

        @Override
        public String toString() {
            return "arcane surge";
        }
    },

    SILENCE(4 , true ,true){
        @Override
        public String doskill(Knight knight, Knight target) {
            return knight.stun(target);
        }
    },

    ICEBLAST(3 , true ,true){
        @Override
        public String doskill(Knight knight, Knight target) {
            StringBuilder output = new StringBuilder();
            output.append(knight.damage(target , ICEBLAST).message);
            output.append(knight.buff(target , 80, "speed"));
            return output.toString();
        }

        @Override
        public String toString() {
            return "ice blast";
        }
    };

    int AP;
    boolean needstarget;
    boolean toenemy;


    public int getAP() {
        return AP;
    }

    SKILL(int AP , boolean needstarget , boolean toenemy) {
        this.AP = AP;
        this.needstarget = needstarget;
        this.toenemy = toenemy;
    }

    public boolean isNeedstarget() {
        return needstarget;
    }

    public boolean isToenemy() {
        return toenemy;
    }

    public static SKILL getSkill(String skill){
        //System.out.println("what");
        //System.out.println(skill);
        switch (skill){
            case "shield bash":
                return SHIELDBASH;
            case "fortify":
                return FORTIFY;
            case "ice blast":
                return ICEBLAST;
            case "fireball":
                return FIREBALL;
            case "lightning strike":
                return LIGHTNINGSTRIKE;
            case "heal":
                return HEAL;
            case "group heal":
                return GROUPHEAL;
            case "heavy strike":
                return HEAVYSTRIKE;
            case "revive":
                return REVIVE;
            case "berserk":
                return BERSERK;
            case "rally":
                return RALLY;
            case "arcane surge":
                return ARCANESURGE;
            case "armor break":
                return ARMORBREAK;
            case "cleanse":
                return CLEANSE;
            case "life steal":
                return LIFESTEAL;
            case "slash":
                return SLASH;
            case "strike command":
                return STRIKECOMMAND;
            case "silence":
                return SILENCE;
        }

        return null;
    }
    
    @Override
    public String toString() {
        return super.toString().toLowerCase();
    }

    public String doskill(Knight knight , Knight target){
        return "";
    }
}
