package Enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum GeneralCommands {

    SHOWMENU("^show\\s+current\\s+menu$"),
    EXIT("^exit$");

    public String getRegex() {
        return regex;
    }

    String regex;

    GeneralCommands(String regex){
        this.regex = regex;
    }
}
