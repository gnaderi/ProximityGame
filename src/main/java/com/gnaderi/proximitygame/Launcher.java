package com.gnaderi.proximitygame;

import java.util.Arrays;

public final class Launcher {
    private static final String UI_OPTION = "--ui";

    private Launcher() {
    }

    public static void main(String[] args) {
        if (args.length > 0 && UI_OPTION.equalsIgnoreCase(args[0])) {
            UiLauncher.main(Arrays.copyOfRange(args, 1, args.length));
            return;
        }
        ConsoleLauncher.main(args);
    }
}
