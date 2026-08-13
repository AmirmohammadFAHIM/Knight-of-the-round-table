package Enums;

public enum ScoreboardCommand {

    SHOW("^show\\s+scoreboard\\s+-t\\s+(?<sort>.+)$"),

    BACK("^back$");

    String regex;

    ScoreboardCommand(String regex) {
        this.regex = regex;
    }

    public String getRegex() {
        return regex;
    }
}
