package View;

import Controllers.Scoreboard;
import Helper.Result;
import Models.App;

public class ScoreboardView {

    public void run(){
        String input ;
        while (App.currentmenu != null && App.currentmenu.getClass().equals(Scoreboard.class)){
            input = AppView.scanner.nextLine().trim();

            Result result = App.generalcommand(input);
            if(result.success){
                if(result.message != null) System.out.println(result.message);
                continue;
            }

            System.out.println(App.scoreboard.passer(input));
        }
    }
}
