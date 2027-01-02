package hu.szamalk.app;

import hu.szamalk.controller.Controller;
import hu.szamalk.model.GameModel;
import hu.szamalk.view.GuiView;
import javafx.application.Platform;

public class Program {
    public static void main(String[] args) {
        Platform.startup(() -> new Controller(new GameModel(), new GuiView()));
    }
}
