package Controllers;

import Enums.SignupCommands;
import Models.App;
import Models.User;

import java.util.regex.Matcher;

public class Signup extends Menu{

    public Signup(String name){
        this.name = name;
    }


    public String signup(String input){
        Matcher matcher = SignupCommands.SIGNUP.getMatcher(input);
        matcher.find();

        String username = matcher.group("username").trim();
        String password = matcher.group("password").trim();

        if(!username.matches(SignupCommands.NAMECHECK.getRegex())){
            return "invalid username";
        }
        else if(App.users.containsKey(username)){
            return "username already exists";
        }
        else if(!password.matches(SignupCommands.PASSCHECK.getRegex())){
            return "invalid password";
        }
        
        User user = new User(username , password);
        App.users.put(username , user);
        return "registered Successfully";
    }
    
    
    
    
    public String login(String input){
        Matcher matcher = SignupCommands.LOGIN.getMatcher(input);
        matcher.find();
        
        String username = matcher.group("username");
        String password = matcher.group("password");
        User user = App.users.get(username);

        if(user == null){
            return "username not found";
        }
        else if(!user.getPassword().equals(password)){
           return  "password incorrect";
        }

        App.currentmenu = App.main;
        App.currentuser = user;
        return "logged in successfully";
        
    }

    public String passer(String input){
        if(input.matches(SignupCommands.SIGNUP.getRegex())){
            return signup(input);
        }
        else if(input.matches(SignupCommands.LOGIN.getRegex())){
            return login(input);
        }
       else return "invalid command";
    }


}
