package View;

import Controllers.Game;
import Helper.Result;
import Models.*;
import Models.Kinghts.Merlin;
import Models.User;

import java.util.Scanner;

public class GameView {

    public void run(){
        String input;
        Game game = (Game) App.currentmenu;
    outer:
        while (App.currentmenu != null && App.currentmenu.getClass().equals(Game.class)){

            while(!game.isstarted){ // till the game ain't started , we choose knights
                System.out.println("choosing knight for "+game.whoischoosing()+":");

                input = AppView.scanner.nextLine().trim();

                Result result = game.gamestarter(input);

                System.out.println(result.message);

                if(result.success){
                    System.out.println("mobarake kheylia");
                    continue outer;
                }
            }


            //System.out.println(game.getCurrentknight() +" is playing...");

            input = AppView.scanner.nextLine().trim();

            Result result2 = App.generalcommand(input);
            if(result2.success){
                if(result2.message != null) System.out.println(result2.message);
                continue;
            }


            result2 = game.passer(input);
            if(result2.message.equalsIgnoreCase("skip")){
                game.handleknightturn();
                System.out.println(game.getCurrentknight().getName() + " is playing...");
                continue ;
            }
            System.out.println(result2.message);
            if(!result2.success){
                continue ;
            }
            game.handleknightturn();

            Result result1 = game.gameover();
            if(result1.success){
                System.out.println(result1.message);
                break ;
            }

            System.out.println(game.getCurrentknight().getName() +" is playing...");

        }


    }


}
