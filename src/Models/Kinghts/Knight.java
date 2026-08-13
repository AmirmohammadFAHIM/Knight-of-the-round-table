package Models.Kinghts;

import Enums.Class;
import Enums.SKILL;
import Helper.Result;

import java.util.ArrayList;

public class Knight {
    protected String name;
    protected int hp;
    protected Class aClass;
    protected int attack;
    protected int defense;
    protected int speed;
    protected int magicattack;
    protected ArrayList<SKILL> skills ;
    /// --------------game datas---------------
    protected boolean isdead = false;
    protected boolean isstunned = false;
    protected int AP = 3;
    public Knight teammate;
    private int team;
    public int damagedealt;
    public int damagetaken;
    public int points;
    //-------------charms---------------
       public int charmattack = 0 ;
       public int charmdmagicattack = 0;
       public int charmdefense = 0;
       public int charmspeed = 0;

    public boolean isIsstunned() {
        return isstunned;
    }

    public void setIsstunned(boolean isstunned) {
        this.isstunned = isstunned;
    }

    public int getAP() {
        return AP;
    }

    public void setAP(int AP) {
        this.AP = AP;
    }

    public boolean isIsdead() {
        return isdead;
    }

    public void setIsdead(boolean isdead) {
        this.isdead = isdead;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAttack() {
        return attack;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public int getDefense() {
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getMagicattack() {
        return magicattack;
    }

    public void setMagicattack(int magicattack) {
        this.magicattack = magicattack;
    }

    public ArrayList<SKILL> getSkills() {
        return skills;
    }

    public void setSkills(ArrayList<SKILL> skills) {
        this.skills = skills;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Class getaClass() {
        return aClass;
    }

    public void setaClass(Class aClass) {
        this.aClass = aClass;
    }

    @Override
    public boolean equals(Object obj) {
        Knight knight = (Knight) obj;
        return this.name.equalsIgnoreCase(knight.name);
    }

    public boolean rateequals(Knight knight){
        if(this.attack == knight.attack &&
        this.magicattack == knight.getMagicattack() &&
        this.defense == knight.getDefense() &&
        this.speed == knight.getSpeed()){
            return true;
        }

        return false;
    }

    public Knight copy(){
        return null;
    }
    

 ////══════════════════════════════════════════════LOGICS═══════════════════════════════════════════════════════
    

    public String attack(Knight toattack ){



        if(toattack.dodge(this)){
            return   "shokhosh enemy dodge dad";
        }


        int damage = (int) Math.max(0, (this.attack + this.magicattack)/2 - (int) (0.3 * toattack.defense));
        toattack.hp -= damage;
        toattack.damagetaken += damage;
        //attacker.damagedealt += damage;
        this.damagedealt += damage;


        if(toattack.hp <= 0){
            toattack.hp = 0;
            toattack.isdead = true;
            return "you dealt "+damage+" damage to "+toattack.name +
                "\n"+ toattack.name +" is dead!";
            
        }
        else{
            return "you dealt "+damage+" damage to "+toattack.name;
        }
        
    }



    public boolean dodge(Knight attacker){

        if(attacker.getaClass().equals(Class.COMMANDER) || attacker.getaClass().equals(Class.WARRIOR)){
            return attacker.getAttack() < this.speed;
        }
        else if(attacker.getaClass().equals(Class.HEALER) || attacker.getaClass().equals(Class.MAGE)){
            return attacker.magicattack < this.speed;
        }

        return false;
    }


    /// ══════════════════════════════════════════════SKILL PERFORMANCES═══════════════════════════════════════════════════════


    public Result damage(Knight todamage , SKILL skill){
        long damage ;
        if(this.aClass == Class.MAGE){
            damage = (long) magicattack;
        }
        else if(skill == SKILL.HEAVYSTRIKE){
            damage = (int)(1.5 * attack )-  (int)(0.3 * todamage.defense);
        }
        else{
            //System.out.println(attack +" " + todamage.defense);
            damage =  (this.attack - (int)(0.3 * todamage.defense));
        }

        todamage.hp -= damage;
        todamage.damagetaken += damage;
        this.damagedealt += damage;

        if(todamage.hp <= 0){
            todamage.hp = 0;
            todamage.isdead = true;
            return new Result(true , skill +" dealt "+ damage+" damage to "+todamage.name+"\n"+todamage.name+" is dead!\n");
        }

        return new Result(true , skill +" dealt "+ damage+" damage to "+todamage.name+"\n");
    }


    public String multitarget(Knight todamage , SKILL skill){//importatnt rule: I should pass the
        // first knight to this function(check it when passing not here)
        StringBuilder stringBuilder = new StringBuilder();
        long damage1;
        long damage2;
        if(this.aClass == Class.MAGE){
            damage1 = this.magicattack;
            damage2 = this.magicattack;
        }
        else{
            damage1 = this.attack - (int)(0.3 * todamage.defense);
            damage2 = this.attack - (int)(0.3 * todamage.teammate.defense);
        }

        if(!todamage.isdead){
            todamage.hp -= (int) damage1;
            stringBuilder.append(skill +" dealt "+(int) damage1+" damage to "+todamage.name+"\n");
            if(todamage.hp <= 0){
                todamage.isdead = true;
                todamage.hp = 0;
                stringBuilder.append(todamage.name+" is dead!\n");
            }
            this.damagedealt += (int) damage1;
        }
        if(!todamage.teammate.isdead){
            todamage.teammate.hp -= (int) damage2;
            stringBuilder.append(skill +" dealt "+(int) damage2+" damage to "+todamage.teammate.name+"\n");
            if(todamage.teammate.hp <= 0){
                todamage.teammate.isdead = true;
                todamage.teammate.hp = 0;
                stringBuilder.append(todamage.teammate.name+" is dead!\n");
            }
            this.damagedealt += (int) damage2;
        }


        return stringBuilder.toString();


    }


    public String stun(Knight tostun){
        tostun.setIsstunned(true);
        return tostun.name+" got stunned\n";
    }

    public String buff(Knight tobuff , float x , String power){
        Knight copy = tobuff.copy();
        Knight copy2 = tobuff.teammate.copy();

        int percenttoshow = (int) (x - 100) ;
        float percent = x / 100;
        if(power.equalsIgnoreCase("clean")){

           if(tobuff.attack < copy.attack) tobuff.attack = copy.attack;
            if(tobuff.magicattack < copy.magicattack) tobuff.magicattack = copy.magicattack;
            if(tobuff.defense < copy.defense) tobuff.defense = copy.defense;
            if(tobuff.speed < copy.speed) tobuff.speed = copy.speed;
            if(tobuff.teammate.attack < copy2.attack) tobuff.teammate.attack = copy2.attack;
            if(tobuff.teammate.magicattack < copy2.magicattack) tobuff.teammate.magicattack = copy2.magicattack;
            if(tobuff.teammate.defense < copy2.defense) tobuff.teammate.defense = copy2.defense;
            if(tobuff.teammate.speed < copy2.speed) tobuff.teammate.speed = copy2.speed;
            //---------debuffing charms----------
            tobuff.debuff();
            tobuff.teammate.debuff();
            //-----------------------
            return "debuffs removed";
        }
        else{
            if(power.equalsIgnoreCase("attack")){
                tobuff.attack = (int)(copy.attack * percent) ;
                tobuff.charmattack = percenttoshow;

                int m = (int) (percent * 100);
                if(percenttoshow < 0) return tobuff.name+"'s attack nerfed by "+Math.abs(percenttoshow)+"%";
                 return tobuff.name+"'s attack buffed by "+Math.abs(percenttoshow)+"%";
            }
            else if(power.equalsIgnoreCase("magic attack")){
                tobuff.magicattack = (int)(copy.magicattack * percent) ;
                tobuff.charmdmagicattack = percenttoshow;
                int m = (int) ((x - 1) * 100);
                if(percenttoshow < 0) return tobuff.name+"'s magic nerfed by "+Math.abs(percenttoshow)+"%";
                return tobuff.name+"'s magic buffed by "+Math.abs(percenttoshow)+"%";
            }
            else if(power.equalsIgnoreCase("defense")){
                tobuff.defense = (int)(copy.defense * percent) ;
                tobuff.charmdefense = percenttoshow;
                int m = (int) ((x - 1) * 100);
                if(percenttoshow < 0) return tobuff.name+"'s defense nerfed by "+Math.abs(percenttoshow)+"%";
                return tobuff.name+"'s defense buffed by "+Math.abs(percenttoshow)+"%";

            }
            else {
               // System.out.println(percent);
                //System.out.println(copy.speed +" " + (float) copy.speed * percent);
                tobuff.speed = (int)(copy.speed * percent) ;
                tobuff.charmspeed = percenttoshow;
                //System.out.println(x - 1);
                int m = (int) ((x - 1) * 100);
                //System.out.println(m +" "+ x);
                if(percenttoshow < 0) return tobuff.name+"'s speed nerfed by "+Math.abs(percenttoshow)+"%";
                return tobuff.name+"'s speed buffed by "+Math.abs(percenttoshow)+"%";

            }
        }
    }



    public String heal(Knight toheal , double x , SKILL skill){
        Knight copy = toheal.copy();

        if(skill == SKILL.REVIVE){
            if(!toheal.isdead){
                return toheal.name+" is not dead";
            }

            toheal.isdead = false;
            ///741096302588528/8589*-9-//oheal.isstunned = false;
            toheal.hp = (int) (copy.hp * 0.1);
            toheal.setAP(3);
            return "teammate revived";
        }



        int a = (int) (copy.hp * x);
        toheal.hp += a;
        if(toheal.hp <= 0){
            toheal.hp = 0;
            toheal.isdead = true;
            return toheal.name +" died!";
        }

        if(toheal.hp > copy.hp) toheal.hp = copy.hp;

        int show = (int) (x * 100);
        if(x < 0){
            return toheal.name +" lost " + Math.abs(show) +"% HP\n";
        }
        else{
            return toheal.name+" got healed by "+Math.abs(show)+"%\n";
        }

    }


    /*public static void main(String[] args){
        Knight Arthur = new Arthur();
        Knight Lancelot = new Lancelot();
        System.out.println(Arthur.attack(Lancelot).message);
    }*/

    @Override
    public String toString() {
        if(this.isdead) return "dead";
        return "alive";
    }

    private String nb(int i){
        if(i < 0) return "nerfed";
        return "buffed";
    }

    public String charmtostring(int i , int x){
        if(i == 1){
            return "attack got " + nb(x) + " by: " + Math.abs(x)+"%\n";
        }
        else if(i == 2){
            return "magic attack got " + nb(x) + " by: " + Math.abs(x)+"%\n";
        }
        else if(i == 3){
            return "defense got " + nb(x) + " by: " + Math.abs(x)+"%\n";
        }
        else{
            return "speed got " + nb(x) + " by: " + Math.abs(x)+"%\n";
        }
    }


    public void debuff(){
        if(this.charmattack < 0) charmattack = 0;
        if(this.charmdmagicattack < 0) charmdmagicattack = 0;
        if(this.charmdefense < 0) charmdefense = 0;
        if(this.charmspeed < 0) charmspeed = 0;
    }




}
