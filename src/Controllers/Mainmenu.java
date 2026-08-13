package Controllers;

import Enums.MainCommands;
import Models.App;
import Models.Kinghts.*;
import Models.User;

import java.util.ArrayList;
import java.util.regex.Matcher;

public class Mainmenu extends Menu{
    public Mainmenu(String name){
        this.name = name;
    }


    public String logout(){
        App.currentmenu = App.signup;
        App.currentuser = null;
        return "logged out successfully";
    }


 ////══════════════════════════════════════════════SHOW KNIGHTS DETAILS═════════════════════════════════════════════════════════

    public String showknightsdetails(){
        StringBuilder stringBuilder = new StringBuilder("characters:\n--------------------\n");

        ArrayList<Knight> knights = new ArrayList<>();
        knights.add(new Arthur());
        knights.add(new Mordred());
        knights.add(new Lancelot());
        knights.add(new Galahad());
        knights.add(new Morgan());
        knights.add(new Merlin());

        for (Knight x : knights){
            stringBuilder.append("name: "+x.getName()+" - class: "+x.getaClass().toString().toLowerCase()+"\n" +
                    "HP: "+x.getHp()+" - attack: "+x.getAttack()+" - magic attack: "+x.getMagicattack()+" - defense: "+x.getDefense()+" - speed: "+x.getSpeed()+"\n" +
                    "skills: "+x.getSkills().get(0).toString().toLowerCase()+" - "+
                    x.getSkills().get(1).toString().toLowerCase()+" - "+x.getSkills().get(2).toString().toLowerCase()+" - "+x.getSkills().get(3).toString().toLowerCase()+"\n" +
                    "--------------------\n");
        }


        return stringBuilder.toString();

    }

    ////══════════════════════════════════════════════SCOREBOARD═══════════════════════════════════════════════════════

    public String scoreboard(){
        App.currentmenu = App.scoreboard;
        return "you're now in scoreboard menu";
    }


    ////══════════════════════════════════════════════START GAME═══════════════════════════════════════════════════════

    public String startgame(String input){

        Matcher matcher = MainCommands.STARTGAME.getMatcher(input);
        matcher.find();
        String username = matcher.group("username");
        User toplay = App.users.get(username);
        if(username.equals(App.currentuser.getUsername())){
            return "you can't play with yourself";
        }
        else if(toplay == null){
            return "invalid player name";
        }


        //game is loading ...
        App.currentuser.setOpponent(toplay);
        toplay.setOpponent(App.currentuser);


        App.currentmenu = new Game("game menu" , App.currentuser , toplay); // Initialize the game baby
        App.game =(Game) App.currentmenu;
        return "you're playing with " + toplay.getUsername();

    }

    /*public static void main(String[] args){
        Main main = new Main("main menu");
        System.out.println(main.showknightsdetails());

    }*/

    public String passer(String input){
        if(input.matches(MainCommands.SHOWKNIGHTDDETAILS.getRegex())){
            return showknightsdetails();
        }
        else if(input.matches(MainCommands.LOGOUT.getRegex())){
            return logout();
        }
        else if(input.matches(MainCommands.STARTGAME.getRegex())){
            return startgame(input);
        }
        else if(input.matches(MainCommands.SCOREBOARD.getRegex())){
            return scoreboard();
        }
        else return "invalid command";


    }

}
