package View;

import Controllers.Signup;
import Helper.Result;
import Models.App;

public class SignupView {

    public void run(){
        String input;

        while (App.currentmenu != null && App.currentmenu.getClass().equals(Signup.class)){
            input = AppView.scanner.nextLine().trim();
            //System.out.println("here nigger");
            Result result = App.generalcommand(input);
            if(result.success){
               if(result.message != null) System.out.println(result.message);
                continue;
            }

            System.out.println(App.signup.passer(input));
        }
    }
}
