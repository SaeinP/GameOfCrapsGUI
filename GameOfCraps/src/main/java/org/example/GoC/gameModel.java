package org.example.GoC;

import javax.swing.*;
import java.util.Random;

public class gameModel {
    private int playerWins;
    private int houseWins;

    private int timesRolled;

    private int rolluno;
    private int rolldos;

    private int bank;

    private int point;

    private int bet;

    private boolean gameStarted;

    private String win = "";



    public gameModel(){
        bet = 0;
        point = -1;
        gameStarted = false;
        houseWins = 0;
        playerWins = 0;
        bank = 0;
        timesRolled = 0;
    }

    public void reset(){
        bet = 0;
        point = -1;
        gameStarted = false;
        houseWins = 0;
        playerWins = 0;
        bank = 0;
        timesRolled = 0;
        win = "";
    }


    public void rolluno(){
        rolluno = new Random().nextInt(6)+1;
    }

    public void rolldos(){
        rolldos = new Random().nextInt(6)+1;
    }

    public void playAgain(){
        bet = 0;
        point = -1;
        timesRolled = 0;
    }

    public int getPlayerWins() {
        return playerWins;
    }
    public void setPlayerWins(int playerWins) {
        this.playerWins = playerWins;
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

    private void incrementTimesRolled(){
        timesRolled++;
    }

    public void checkGame(){
        rolluno();
        rolldos();
        int totalDice = rolluno + rolldos;
        System.out.println(totalDice);
        incrementTimesRolled();
        if (point < 0) {
            if ((totalDice == 7 || totalDice == 11)) {
                plyrWins();
            } else if (totalDice == 2 || totalDice == 3 || totalDice == 12) {
                houseWins();
            } else if ((totalDice == 4 || totalDice == 5 || totalDice == 6 || totalDice == 8 || totalDice == 9 || totalDice == 10) && point < 0) {
                point = totalDice;

            }

        } else {
            if (totalDice == point) {
                plyrWins();
            } else if (totalDice == 7) {
                houseWins();

            }

        }


    }

    public int getRolluno() {
        return rolluno;
    }

    public int getRolldos() {
        return rolldos;
    }

    private void playNext(){
        point = -1;
        timesRolled = 0;

    }

    private void plyrWins() {
        playerWins++;
        bank += bet;
        win = "Plyr";
    }

    private void houseWins(){

        houseWins++;
        bank -= bet;
        win = "Hse";
    }

    public String getWin() {
        return win;
    }

    public int getBet() {
        return bet;
    }

    public int setBet(int bet) {
        if((bet + this.bet >= 0) && (bet + this.bet <= bank)) {
            this.bet += bet;
        }
        return this.bet;
    }

    public int getHouseWins() {
        return houseWins;
    }

    public void setHouseWins(int houseWins) {
        this.houseWins = houseWins;
    }

    public int getTimesRolled() {
        return timesRolled;
    }

    public void setTimesRolled(int timesRolled) {
        this.timesRolled = timesRolled;
    }

    public int getBank() {
        return bank;
    }

    public void setBank(int bank) {
        this.bank = bank;
    }

    public int getPoint() {
        return point;
    }

    public void setPoint(int point) {
        this.point = point;
    }



}
