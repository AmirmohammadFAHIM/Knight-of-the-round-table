package Controllers;

import Enums.ScoreboardCommand;
import Models.App;
import Models.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Scoreboard extends Menu{
    public Scoreboard(String name){
        this.name = name;
    }

    public String show(String input){
        Pattern pattern = Pattern.compile(ScoreboardCommand.SHOW.getRegex());
        Matcher matcher = pattern.matcher(input);
        matcher.find();

        String sorttype = matcher.group("sort");
        if(sorttype.equalsIgnoreCase("point")){
            return sort(1);
        }
        else if(sorttype.equalsIgnoreCase("games_played")){
            return sort(2);
        }
        else if(sorttype.equalsIgnoreCase("games_won")){
            return sort(3);
        }
        else return "invalid sort type";
    }

    private String sort(int x){
        StringBuilder c = new StringBuilder();
        if(x == 1){
            User[] a = App.users.values().toArray(new User[0]);
            User[] copy = a.clone();
            Arrays.sort(copy ,Comparator.comparing((User b) -> b.getPoints()).reversed()
                    .thenComparingInt(i -> i.signuptime));
            for (User u : copy){
                c.append(u.getUsername()+"-> points: "+u.getPoints()+"\n");
            }
        }
        else if(x == 2){
            User[] a = App.users.values().toArray(new User[0]);
            User[] copy = a.clone();
            Arrays.sort(copy, Comparator.comparingInt((User i) -> i.getGamesplayed()).reversed()
                    .thenComparingInt(i -> i.signuptime));
            for (User u : copy){
                c.append(u.getUsername()+"-> games played: "+u.getGamesplayed()+"\n");
            }
        }
        else {
            User[] a = App.users.values().toArray(new User[0]);
            User[] copy = a.clone();
            Arrays.sort(copy ,Comparator.comparing((User b) -> b.getGameswon()).reversed()
                    .thenComparingInt(i -> i.signuptime));
            for (User u : copy){
                c.append(u.getUsername()+"-> games won: "+u.getGameswon()+"\n");
            }
        }

        return c.toString();
    }



    public String back(){
        App.currentmenu = App.main;
        return "you're now in main menu";
    }


    public String passer(String input){
        if(input.matches(ScoreboardCommand.SHOW.getRegex())){
            return show(input);
        }
        else if(input.matches(ScoreboardCommand.BACK.getRegex())){
            return back();
        }
        else return "invalid command";
    }
}
