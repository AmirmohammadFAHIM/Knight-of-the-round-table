package Enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum MainCommands {

    LOGOUT("^logout$"),
    
    SHOWKNIGHTDDETAILS("^show\\s+knights\\s+details$"),
    
    SCOREBOARD("^scoreboard$"),

    STARTGAME("^play\\s+against\\s+(?<username>.+)$");

    public String getRegex() {
        return regex;
    }

    MainCommands(String regex) {
        this.regex = regex;
    }

    String regex;

    public Matcher getMatcher(String input){
        Pattern pattern = Pattern.compile(this.regex);
        return pattern.matcher(input);
    }
}
