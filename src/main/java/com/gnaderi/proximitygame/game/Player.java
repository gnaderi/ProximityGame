package com.gnaderi.proximitygame.game;

import java.util.Random;

public class Player implements IPlayable, Runnable {
    private int id;
    private int numberOfYellowCard;
    private boolean haveRedCard = false;
    private boolean isEjected = false;
    private int xCoordinate;
    private int yCoordinate;
    private Referee referee;
    private int privateZone;
    private boolean waitingMode = false;
    private boolean gameFinished = false;

    public Player() {
        this.id = 0;
        this.privateZone = 2;
        this.referee = null;
        this.numberOfYellowCard = 0;
    }

    public Player(int id, int privateZone, Referee referee) {
        super();
        this.id = id;
        this.privateZone = privateZone;
        this.referee = referee;

    }

    public int getId() {
        return id;
    }

    public int getNumberOfYellowCard() {
        return numberOfYellowCard;
    }

    public void takeYellowCard() {
        this.numberOfYellowCard++;
    }

    public void setNumberOfYellowCard(int numberOfYellowCard) {
        this.numberOfYellowCard = numberOfYellowCard;
    }

    public boolean isHaveRedCard() {
        return haveRedCard;
    }

    public void setHaveRedCard(boolean haveRedCard) {
        this.haveRedCard = haveRedCard;
    }

    public boolean isEjected() {
        return isEjected;
    }

    public void setEjected(boolean ejected) {
        isEjected = ejected;
    }

    public int getxCoordinate() {
        return xCoordinate;
    }

    public void setxCoordinate(int xCoordinate) {
        this.xCoordinate = xCoordinate;
    }

    public int getyCoordinate() {
        return yCoordinate;
    }

    public void setyCoordinate(int yCoordinate) {
        this.yCoordinate = yCoordinate;
    }

    public int getPrivateZone() {
        return privateZone;
    }


    public void move() {
        Random r = new Random();
        if (r.nextBoolean()) {
            if (!r.nextBoolean())
                this.xCoordinate++;
            else
                this.yCoordinate++;
        } else {
            if (!r.nextBoolean())
                this.xCoordinate--;
            else
                this.yCoordinate--;
        }
        referee.checkPlayerMove(this);
    }

    public void waitOutSide() {
        try {
            waitingMode = true;
            System.out.println("Player[" + id + "] waiting outside of the field!");
            Thread.sleep(REENTER_TIME_INTERVAL);
            System.out.println("Player[" + id + "] reenter to the field!");
            waitingMode = false;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void run() {
        while (!isEjected && !gameFinished) {
            try {
                Thread.sleep(MOVE_TIME_INTERVAL);
                move();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }

    public boolean isWaitingMode() {
        return waitingMode;
    }

    public void setGameFinished(boolean gameFinished) {
        this.gameFinished = gameFinished;
    }


}
