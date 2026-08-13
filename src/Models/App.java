package Models;

import Controllers.*;
import Enums.GeneralCommands;
import Helper.Result;
import Models.Kinghts.*;

import java.util.LinkedHashMap;

public class App {

    /// -----------------menus------------
    public static Mainmenu main = new Mainmenu("main menu");
    public static Signup signup = new Signup("signup menu");
    public static Game game = new Game("game menu" , null , null);
    public static Scoreboard scoreboard = new Scoreboard("scoreboard menu");

    /// -----------------datas------------------
    public static LinkedHashMap<String , User> users = new LinkedHashMap<>();
    public static Menu currentmenu = signup;//at the beginning of the game we're at the signup menu
    public static User currentuser;
    public static int id = 1;
    //-----------------copies of knights--------------------
    public static Arthur arthur = new Arthur();
    public static Mordred mordred = new Mordred();
    public static Lancelot lancelot = new Lancelot();
    public static Galahad galahad = new Galahad();
    public static Morgan morgan = new Morgan();
    public static Merlin merlin = new Merlin();
    /// ----------------general functions-----------------------


    public static String showmenu(){
        Menu menu = App.currentmenu;
        return "current menu: "+menu.name;
    }

    public static void exit(){
        App.currentmenu = null;
    }
    
    public static Result generalcommand(String input){
        if(input.matches(GeneralCommands.SHOWMENU.getRegex())){
            return new Result(true , showmenu());
        }
        else if(input.matches(GeneralCommands.EXIT.getRegex())){
            exit();
            return new Result(true , null);
        }
        else return new Result(false , null);
    }


    /*public static void main(String[] args){

        Knight knight = new Arthur();
        Knight knight1 = new Morgan();
        System.out.println(knight.getSkills().getFirst().toString());
        System.out.println(knight.getSkills().getFirst().doskill(knight , knight1));
    }*/
}
