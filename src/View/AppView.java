package View;

import Controllers.Game;
import Controllers.Mainmenu;
import Controllers.Scoreboard;
import Controllers.Signup;
import Models.App;

import java.util.Scanner;

public class AppView {
    public static Scanner scanner = new Scanner(System.in);
    private App app = new App();
    private MainView mainView = new MainView();
    private GameView gameView = new GameView();
    private SignupView signupView = new SignupView();
    private ScoreboardView scoreboardView = new ScoreboardView();

    public void run(){

        while (App.currentmenu != null){
            if(App.currentmenu.getClass().equals(Mainmenu.class)){
                mainView.run();
            }
            else if(App.currentmenu.getClass().equals(Game.class)){
                gameView.run();
            }
            else if(App.currentmenu.getClass().equals(Signup.class)){
                signupView.run();
            }
            else if(App.currentmenu.getClass().equals(Scoreboard.class)){
                scoreboardView.run();
            }
        }
    }



}
