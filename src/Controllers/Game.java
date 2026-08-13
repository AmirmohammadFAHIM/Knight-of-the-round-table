package Controllers;

import Enums.GameCommands;
import Enums.SKILL;
import Helper.Result;
import Models.App;
import Models.User;
import Models.Kinghts.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import java.util.regex.Matcher;

public class Game extends Menu{
    private User a; //first player
    private User b; //second player
    private Knight currentknight;
    private User currentuser ;
    private ArrayList<Knight> knights ;
    public int i = 1;


    public Knight getCurrentknight() {
        return currentknight;
    }

    public void setCurrentknight(Knight currentknight) {
        this.currentknight = currentknight;
    }

    public boolean isstarted = false;



    public Game(String name , User first , User second ){
        this.a = first;
        this.b = second;
        this.name = name;
        //this.knights = new ArrayList<>();
    }

    //public void initgame()

    public User getA() {
        return a;
    }

    public void setA(User a) {
        this.a = a;
    }

    public User getB() {
        return b;
    }

    public void setB(User b) {
        this.b = b;
    }

    public boolean isIsstarted() {
        return isstarted;
    }

    public void setIsstarted(boolean isstarted) {
        this.isstarted = isstarted;
    }

    public String choosnight(int i , String input){
        String knightname = input.toLowerCase();
        User chooser;
        if(i == 1){
            chooser = a;
        }
        else{
            chooser = b;
        }
        Knight knight = null;


        if(knightname.equalsIgnoreCase("Arthur")){
            knight = new Arthur();
        }  else if(knightname.equalsIgnoreCase("Morgan")){
            knight = new Morgan();
        }  else if(knightname.equalsIgnoreCase("Mordred")){
            knight = new Mordred();
        }  else if (knightname.equalsIgnoreCase("Lancelot")) {
            knight = new Lancelot();
        }  else if(knightname.equalsIgnoreCase("Galahad")){
            knight = new Galahad();
        } else if (knightname.equalsIgnoreCase("Merlin")) {
            knight = new Merlin();
        }else{
            return "invalid knight name";
        }

        if(chooser.getKnight1() != null && chooser.getKnight1().equals(knight)){
           return  "you've already chosen this knight";
        }



        if(chooser.getKnight1() == null){
            chooser.setKnight1(knight);
        }
        else{
            chooser.setKnight2(knight);
        }

        return  "knight selected successfully";


    }




    public Result gamestarter(String input){
        Result result = new Result(false , null);
        if(a.getKnight1() == null || a.getKnight2() == null){
            result.message = choosnight(1 , input);
        }
        else if(b.getKnight1() == null || b.getKnight2() == null){
             result.message = choosnight(2 , input);
        }

        if(b.getKnight2() != null){
            result.success = true;
            Game currentmenu = (Game) App.currentmenu;
            a.getKnight1().teammate = a.getKnight2();
            a.getKnight2().teammate = a.getKnight1();
            b.getKnight1().teammate = b.getKnight2();
            b.getKnight2().teammate = b.getKnight1();

            this.currentuser = a;
            this.currentknight = a.getKnight1();

            currentmenu.isstarted = true; // start the goddamn game baby!!
            return result;
        }
        else return result;
    }


    public String whoischoosing() {
        if(a.getKnight1() == null || a.getKnight2() == null){
            return a.getUsername();
        }
        else return b.getUsername();
    }



    ////══════════════════════════════════════════════GAME LOGIC═══════════════════════════════════════════════════════
    ////══════════════════════════════════════════════GAME LOGIC═══════════════════════════════════════════════════════
    ////══════════════════════════════════════════════GAME LOGIC═══════════════════════════════════════════════════════
    ////══════════════════════════════════════════════GAME LOGIC═══════════════════════════════════════════════════════
    ////══════════════════════════════════════════════GAME LOGIC═══════════════════════════════════════════════════════



    ////══════════════════════════════════════════════SHOW TURN═══════════════════════════════════════════════════════

    public String showturn(){
        return "you are now playing as "+currentuser.getUsername()+"'s "+currentknight.getName();
    }

    ////══════════════════════════════════════════════SKIP═══════════════════════════════════════════════════════

    public String skip(){
         //handleknightturn();
         //return currentknight.getName() + " is playing...";
        return "skip";
    }

    public void handleknightturn(){

        currentknight.setAP(currentknight.getAP() + 2);
        if(currentknight.getAP() > 5) currentknight.setAP(5);
        
        if(currentknight == a.getKnight1()){
            currentknight = a.getKnight2();
        }
        else if(currentknight == a.getKnight2()){
            currentknight = b.getKnight1();
            currentuser = b;
        }
        else if(currentknight == b.getKnight1()){
            currentknight = b.getKnight2();
            
        }
        else if(currentknight == b.getKnight2()){
            currentknight = a.getKnight1();
            currentuser = a;
        }

        if(currentknight.isIsstunned()){
            currentknight.setIsstunned(false);
            currentknight.setAP(currentknight.getAP() - 2);
            handleknightturn();
        }
        else if(currentknight.isIsdead()){
            currentknight.setAP(currentknight.getAP() - 2);
            handleknightturn();
        }

    }


    ////══════════════════════════════════════════════SHOW DETAILS═══════════════════════════════════════════════════════



    public String showdetails(){
        Knight x = currentknight;
        StringBuilder stringBuilder = new StringBuilder(currentuser.getUsername()+"'s "+currentknight.getName()+" details: \n" +
                "--------------------\n" +
                "skills: \n" +x.getSkills().get(0)+"-> AP: "+x.getSkills().get(0).getAP()+"\n" +x.getSkills().get(1)+"-> AP: "+x.getSkills().get(1).getAP()+"\n" +x.getSkills().get(2)+"-> AP: "+x.getSkills().get(2).getAP()+"\n" +x.getSkills().get(3)+"-> AP: "+x.getSkills().get(3).getAP()+"\n" +
                "--------------------\n" +
                "AP: "+x.getAP()+"\n" +
                "--------------------\n" +
                "charms: \n");

            if(currentknight.charmspeed == 0 && currentknight.charmdefense == 0
            && currentknight.charmattack == 0 && currentknight.charmdmagicattack == 0){
                stringBuilder.append("you have no charms on yourself\n");
            }
            else{
                if(currentknight.charmattack != 0) stringBuilder.append(
                        currentknight.charmtostring(1 , currentknight.charmattack));
                if(currentknight.charmdmagicattack != 0) stringBuilder.append(
                        currentknight.charmtostring(2 , currentknight.charmdmagicattack));
                if(currentknight.charmdefense != 0) stringBuilder.append(
                        currentknight.charmtostring(3 , currentknight.charmdefense));
                if(currentknight.charmspeed != 0) stringBuilder.append(
                        currentknight.charmtostring(4 , currentknight.charmspeed));

            }

            return stringBuilder.toString();

            

    }


    ////══════════════════════════════════════════════SHOW STATS═══════════════════════════════════════════════════════


    public String stats(String input){

        Matcher matcher = GameCommands.SHOWSTATS.getMatcher(input);
        matcher.find();
        String username = matcher.group("username");
        String knightname = matcher.group("knight");
        Result result = check(username , knightname);
        if(!result.success){
            return result.message;
        }

        if(result.message.equals("11")){
            return "name: "+a.getKnight1().getName()+" - class: "+a.getKnight1().getaClass().toString().toLowerCase()+"\n" +
                    "HP: "+a.getKnight1().getHp()+" - attack: "+(int)a.getKnight1().getAttack()+
                    " - magic attack: "+(int)a.getKnight1().getMagicattack()+" - defense: "
                    +(int)a.getKnight1().getDefense()+" - speed: "+(int)a.getKnight1().getSpeed();
        }
        else if(result.message.equals("12")){
            return "name: "+a.getKnight2().getName()+" - class: "+a.getKnight2().getaClass().toString().toLowerCase()+"\n" +
                    "HP: "+a.getKnight2().getHp()+" - attack: "+(int)a.getKnight2().getAttack()+
                    " - magic attack: "+(int)a.getKnight2().getMagicattack()+" - defense: "
                    +(int)a.getKnight2().getDefense()+" - speed: "+(int)a.getKnight2().getSpeed();
        }
        else if(result.message.equals("21")){
            return "name: "+b.getKnight1().getName()+" - class: "+b.getKnight1().getaClass().toString().toLowerCase()+"\n" +
                    "HP: "+b.getKnight1().getHp()+" - attack: "+(int)b.getKnight1().getAttack()+
                    " - magic attack: "+(int)b.getKnight1().getMagicattack()+" - defense: "
                    +(int)b.getKnight1().getDefense()+" - speed: "+(int)b.getKnight1().getSpeed();
        }
        else{
            return "name: "+b.getKnight2().getName()+" - class: "+b.getKnight2().getaClass().toString().toLowerCase()+"\n" +
                    "HP: "+b.getKnight2().getHp()+" - attack: "+(int)b.getKnight2().getAttack()+
                    " - magic attack: "+(int)b.getKnight2().getMagicattack()+" - defense: "
                    +(int)b.getKnight2().getDefense()+" - speed: "+(int)b.getKnight2().getSpeed();
        }
        
    }

    private Result check(String username , String knightname){
        //System.out.println(username + knightname);
        if(username.equals(a.getUsername())){
            if(knightname.equalsIgnoreCase(a.getKnight1().getName())){
                    return new Result(true , "11");
            }
            else if(knightname.equalsIgnoreCase(a.getKnight2().getName())){
                    return new Result(true , "12");
            }
            else{
                return new Result(false,"knight doesn't exist");
            }
        }
        else if(username.equals(b.getUsername())){
            //System.out.println(b.getKnight2().getName().equalsIgnoreCase(knightname));
            if(knightname.equalsIgnoreCase(b.getKnight1().getName())){
                    return new Result(true , "21");
            }
            else if(knightname.equalsIgnoreCase(b.getKnight2().getName())){
                    return new Result(true , "22");
            }
            else{
                return new Result(false,"knight doesn't exist");
            }
        }
        else{
            return new Result(false , "player doesn't exist");
        }
    }

    ////══════════════════════════════════════════════ATTACK═══════════════════════════════════════════════════════


    public Result attack(String input){
        Matcher matcher = GameCommands.ATTACK.getMatcher(input);
        matcher.find();
        String knigtname = matcher.group("knight");
        Knight toattack = null;
        int turn = i % 4;
        if(currentuser.equals(a)){//player is a
            if(b.getKnight1().getName().equalsIgnoreCase(knigtname) ){
                toattack = b.getKnight1();
            }
            else if(b.getKnight2().getName().equalsIgnoreCase(knigtname) ) {
                toattack = b.getKnight2();
            }
            else if(currentknight.getName().equalsIgnoreCase(knigtname)){
                return new Result(false ,"you can't attack yourself");
            }
            else{
                if(currentknight.equals(a.getKnight1())){
                    if(a.getKnight2().getName().equalsIgnoreCase(knigtname)){
                        return new Result(false ,"you can't attack your own teammate");
                    }
                }
                else{
                    if(a.getKnight1().getName().equalsIgnoreCase(knigtname)){
                        return new Result(false, "you can't attack your own teammate");
                    }
                }
            }
            
        }
        if(currentuser.equals(b)){//player is a
            if(a.getKnight1().getName().equalsIgnoreCase(knigtname) ){
                toattack = a.getKnight1();
            }
            else if(a.getKnight2().getName().equalsIgnoreCase(knigtname) ) {
                toattack = a.getKnight2();
            }
            else if(currentknight.getName().equalsIgnoreCase(knigtname)){
                return new Result(false,"you can't attack yourself");
            }
            else{
                if(currentknight.equals(b.getKnight1())){
                    if(b.getKnight2().getName().equalsIgnoreCase(knigtname)){
                        return new Result(false ,"you can't attack your own teammate");
                    }
                }
                else{
                    if(b.getKnight1().getName().equalsIgnoreCase(knigtname)){
                        return new Result(false,"you can't attack your own teammate");
                    }
                }
            }
            
        }

        if(toattack == null || toattack.isIsdead()){
            return new Result(false , "enemy doesn't exist");
        }
        

        return new Result(true, currentknight.attack(toattack));

        
    }


    ////══════════════════════════════════════════════SKILL═══════════════════════════════════════════════════════


    public Result skill(String input){
        Matcher matcher = GameCommands.SKILL.getMatcher(input);
        matcher.find();
        String skillname = matcher.group("skill").trim().toLowerCase();
        String target = matcher.group("knight");
        if(target != null) target = target.trim();
        Knight targetknight = null;

        SKILL skill = SKILL.getSkill(skillname);
        Result result = err(input);
        if(!result.success){
            return result;
        }

        if(skill.isToenemy()){/// look for the enemy
            if(!skill.isNeedstarget()){/// ════════════════════════TARGETLESS═══════════════════════════════
                currentknight.setAP(currentknight.getAP() - skill.getAP());
                return new Result(true , skill.doskill(currentknight , currentuser.getOpponent().getKnight1()));
            }

            /// ═══════════════════════════TARGET════════════════════════════

            if(target.equalsIgnoreCase(currentuser.getOpponent()
                    .getKnight1().getName())) targetknight = currentuser.getOpponent().getKnight1();
            else if(target.equalsIgnoreCase(currentuser.getOpponent()
                    .getKnight2().getName())) targetknight = currentuser.getOpponent().getKnight2();

            /// ════════════════════════TARGET IS DEAD═══════════════════════════════
            if(targetknight.isIsdead()){
                return new Result(false , "selected knight doesn't exist");
            }

            /// ══════════════════════════FINE , DO THE SKILL═════════════════════════════
            currentknight.setAP(currentknight.getAP() - skill.getAP());
            return new Result(true ,skill.doskill(currentknight , targetknight));
        }





        else{

            if(!skill.isNeedstarget()){/// ════════════════════TARGETLESS═══════════════════════════════════
                currentknight.setAP(currentknight.getAP() - skill.getAP());
                return new Result(true ,skill.doskill(currentknight , currentuser.getKnight1()));
            }
            /// ═════════════════════════TARGET══════════════════════════════

            if(target.equalsIgnoreCase(currentuser
                    .getKnight1().getName())) targetknight = currentuser.getKnight1();
            else if(target.equalsIgnoreCase(currentuser
                    .getKnight2().getName())) targetknight = currentuser.getKnight2();

            /// ═════════════════════════TARGET IS DEAD══════════════════════════════

            if(targetknight.isIsdead() && skill != SKILL.REVIVE){
                return new Result(false , "selected knight doesn't exist");
            }

           /// ═════════════════════════FINE , DO THE SKILL══════════════════════════════
            currentknight.setAP(currentknight.getAP() - skill.getAP());
            return new Result(true ,skill.doskill(currentknight , targetknight));

        }


    }

    private Result err(String input){
        Matcher matcher = GameCommands.SKILL.getMatcher(input);
        matcher.find();
        String skillname = matcher.group("skill").trim().toLowerCase();
        String target = matcher.group("knight");
        if(target != null) target = target.trim();
        SKILL skill = SKILL.getSkill(skillname);
        Knight knight ;

        //System.out.println(skillname);

        if(skill == null){
            return new Result(false , "skill doesn't exist");
        }
        else if(!currentknight.getSkills().contains(skill)){
            return new Result(false,"you don't have this skill");
        }
        else if(target != null && !skill.isNeedstarget()){
            return new Result(false , "this skill doesn't need target");
        }

        
        if(skill.isToenemy() && skill.isNeedstarget()){
            if(!currentuser.getOpponent().getKnight1().getName().equalsIgnoreCase(target) &&
                    !currentuser.getOpponent().getKnight2().getName().equalsIgnoreCase(target) && target != null){
                return new Result(false , "selected knight doesn't exist");
            }
        }
        else if(!skill.isToenemy() && skill.isNeedstarget()){
            if(!currentuser.getKnight1().getName().equalsIgnoreCase(target) &&
            !currentuser.getKnight2().getName().equalsIgnoreCase(target) && target != null){
                return new Result(false , "selected knight doesn't exist");
            }
        }

        if(target == null && skill.isNeedstarget()){
            return new Result(false , "this skill needs a target");
        }
        else if(skill.getAP() > currentknight.getAP()){
            return new Result(false , "you don't have enough AP");
        }
        


    return new Result(true , null);

    }

    /*private Knight findtarget(String targetname){



        /*if(a.getKnight1().getName().equalsIgnoreCase(targetname)){
            return a.getKnight1();
        }
        else if(a.getKnight2().getName().equalsIgnoreCase(targetname)){
            return a.getKnight2();
        }
        else if(b.getKnight1().getName().equalsIgnoreCase(targetname)){
            return b.getKnight1();
        }
        else if(b.getKnight2().getName().equalsIgnoreCase(targetname)){
            return b.getKnight2();
        }
        else return null;

    }*/

    public Result passer(String input){



        if(input.matches(GameCommands.SHOWTURN.getRegex())){
            return new Result(false , showturn());
        }
        else if(input.matches(GameCommands.SHOWDETAILS.getRegex())){
           return new Result(false , showdetails());
        }
        else if(input.matches(GameCommands.SHOWSTATS.getRegex())){
           return new Result(false , stats(input));
        }
        else if(input.matches(GameCommands.ATTACK.getRegex())){
            return attack(input);
        }
        else if(input.matches(GameCommands.SKILL.getRegex())){

            return  skill(input);
        }
        else if(input.matches(GameCommands.SKIP.getRegex())){
            return new Result(true , skip());
        }
        else{
            return new Result(false,"invalid command");
        }
    }



    public Result gameover(){
        User winner;
        User loser;
        if(a.getKnight1().isIsdead() && a.getKnight2().isIsdead()){
            winner = b;
            loser = a;
        }
        else if(b.getKnight1().isIsdead() && b.getKnight2().isIsdead()) {
            winner = a;
            loser = b;
        }
        else return new Result(false , null); //game's not over


        /// ══════════════════════════════════════════════CALCULATING POINTS══════════════════════════════════════════════
        a.getKnight1().damagetaken = Math.max(0 , a.getKnight1().copy().getHp() - a.getKnight1().getHp());
        a.getKnight2().damagetaken = Math.max(0 , a.getKnight2().copy().getHp() - a.getKnight2().getHp());
        b.getKnight1().damagetaken = Math.max(0 , b.getKnight1().copy().getHp() - b.getKnight1().getHp());
        b.getKnight2().damagetaken = Math.max(0 , b.getKnight2().copy().getHp() - b.getKnight2().getHp());


        int wk1p = winner.getKnight1().damagedealt - winner.getKnight1().damagetaken;
        int wk2p = winner.getKnight2().damagedealt - winner.getKnight2().damagetaken;
        if(!winner.getKnight1().isIsdead()) wk1p = (int) (wk1p * 1.5);
        if(!winner.getKnight2().isIsdead()) wk2p = (int) (wk2p * 1.5);
        int lk1p = loser.getKnight1().damagedealt - loser.getKnight1().damagetaken;
        int lk2p = loser.getKnight2().damagedealt - loser.getKnight2().damagetaken;
        int winnerpoints = wk1p + wk2p;
        int loserpoints = lk1p + lk2p;


        /// ═══════════════════════════════════════FIXING MENU═════════════════════════════════════════════════════
        App.currentmenu = App.main;
        /// ══════════════════════════════════════════════

        Result result = new Result(true , "war has ended\n" +
                "--------------------\n" +
                "winner: "+winner.getUsername()+" - points: "+winnerpoints+"\n" +winner.getUsername()+"'s "+winner.getKnight1().getName()+": damage dealt: "+winner.getKnight1().damagedealt+" - HP remained: "+winner.getKnight1().getHp()+
                " - "+winner.getKnight1().toString()+" - point: "+wk1p+"\n" +winner.getUsername()+"'s "+winner.getKnight2().getName()+": damage dealt: "+winner.getKnight2().damagedealt+" - HP remained: "+winner.getKnight2().getHp()+
                " - "+winner.getKnight2().toString()+" - point: "+wk2p+"\n" +
                "--------------------\n" +
                "loser: "+loser.getUsername()+" - points: "+loserpoints+"\n" +loser.getUsername()+"'s "+loser.getKnight1().getName()+": damage dealt: "+loser.getKnight1().damagedealt+" - HP remained: "+loser.getKnight1().getHp()+
                " - "+loser.getKnight1().toString()+" - point: "+lk1p+"\n" +loser.getUsername()+"'s "+loser.getKnight2().getName()+": damage dealt: "+loser.getKnight2().damagedealt+" - HP remained: "+loser.getKnight2().getHp()+
                " - "+loser.getKnight2().toString()+" - point: "+lk2p);

        /// ══════════════════════════════════════════════CHANGING POINTS/// ══════════════════════════════════════════════
        loser.setPoints(loser.getPoints() + loserpoints);
        winner.setPoints(winner.getPoints() + winnerpoints);
        /// ══════════════════════════════════════════════UPDATING STATS & FINISHING THE GAME══════════════════════════════════════════════
        a.setOpponent(null);
        a.setKnight1(null);
        a.setKnight2(null);
        b.setOpponent(null);
        b.setKnight1(null);
        b.setKnight2(null);
        winner.setGameswon(winner.getGameswon() + 1);
        winner.setGamesplayed(winner.getGamesplayed() + 1);
        loser.setGamesplayed(loser.getGamesplayed() + 1);
        App.currentmenu = App.main;
        /// ══════════════════════════════════════════════GAME OVER══════════════════════════════════════════════

        return result;

    }
      


}
