package Enums;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum GameCommands {

    SKIP("^skip\\s+turn$"),

    SKILL("^skill\\s+-s\\s+(?<skill>.+?)(\\s+-k\\s+(?<knight>.+))?$"),

    ATTACK("^attack\\s+-k\\s+(?<knight>.+)$"),

    SHOWSTATS("^show\\s+stats\\s+-k\\s+(?<knight>.+?)\\s+-u\\s+(?<username>.+)$"),

    SHOWDETAILS("^show\\s+details$"),

    SHOWTURN("^show\\s+turn$");

    GameCommands(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }

    String regex;

    public Matcher getMatcher(String input){
        Pattern pattern = Pattern.compile(this.regex);
        return pattern.matcher(input);
    }
}
