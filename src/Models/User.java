package Models;

import Models.Kinghts.Knight;

public class User {
    private String username;
    private String password;
    private Knight knight1;
    private Knight knight2;
    private User opponent;
    private int points = 0;
    private int gamesplayed = 0;
    private int gameswon = 0;
    public int signuptime ;

    public int getGameswon() {
        return gameswon;
    }

    public void setGameswon(int gameswon) {
        this.gameswon = gameswon;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public int getGamesplayed() {
        return gamesplayed;
    }

    public void setGamesplayed(int gamesplayed) {
        this.gamesplayed = gamesplayed;
    }

    public User getOpponent() {
        return opponent;
    }



    public void setOpponent(User opponent) {
        this.opponent = opponent;
    }

    public Knight getKnight1() {
        return knight1;
    }

    public void setKnight1(Knight knight1) {
        this.knight1 = knight1;
    }

    public Knight getKnight2() {
        return knight2;
    }

    public void setKnight2(Knight knight2) {
        this.knight2 = knight2;
    }

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.signuptime = App.id;
        App.id += 1;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
