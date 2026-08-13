package Enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum SignupCommands {

    SIGNUP("^signup\\s+-username\\s+(?<username>.+?)\\s+-password\\s+(?<password>.+)$"),

    LOGIN("^login\\s+-username\\s+(?<username>.+?)\\s+-password\\s+(?<password>.+)$"),

    NAMECHECK("[a-zA-Z]{1}[A-Za-z\\d_]*"),

    PASSCHECK("[A-Za-z]{1}\\S*[%@#$^&!]+\\S*");

    SignupCommands(String regex){
        this.regex = regex;
    }

    public Matcher getMatcher(String input){
        Pattern pattern = Pattern.compile(this.regex);
        return pattern.matcher(input);
    }

    String regex;

    public String getRegex() {
        return regex;
    }
}
