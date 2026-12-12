package com.gnaderi.proximitygame;

import com.gnaderi.proximitygame.game.Playground;

public class Launcher {
    public static void main(String[] args) {
        Launcher launcher = new Launcher();
        try {


            if (args.length <= 1)
                launcher.launch(30, 30, 10, 2);
            else {
                int x = Integer.parseInt(args[1]);
                int y = Integer.parseInt(args[2]);
                int numberOfPlayer = Integer.parseInt(args[3]);
                int playerPrivateZone = 2;
                if (args.length > 4)
                    playerPrivateZone = Integer.parseInt(args[4]);
                launcher.launch(x, y, numberOfPlayer, playerPrivateZone);
            }
        } catch (Exception ex) {
            launcher.launch(30, 30, 10, 2);
        }
    }

    public void launch(int width, int height, int numberOfPlayer, int privateZone) {
        System.out.println(" ========================Proximity Game===================================  ");
        Playground playground = new Playground(width, height, numberOfPlayer, privateZone);
        Thread thread = new Thread(playground, "Playground_Thread");
        thread.start();
    }
}
