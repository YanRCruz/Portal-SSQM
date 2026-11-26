package com.ssqm.portal.view.navigation.managers;

import javafx.stage.Stage;
import javafx.stage.Window;

final class JanelaEmUso {
    private JanelaEmUso() {}

    static Window getJanelaEmUso(Stage primaryStage) {
        for (Window w: Window.getWindows()) {
            if (w instanceof Stage && w.isFocused()) {
                return w;
            }
        }

        return primaryStage;
    }
}
