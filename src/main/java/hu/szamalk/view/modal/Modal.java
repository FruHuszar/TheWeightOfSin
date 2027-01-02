package hu.szamalk.view.modal;

import javafx.scene.layout.StackPane;

// A darkened layer over the whole window
public abstract class Modal extends StackPane {
    public Modal() {
        setStyle("-fx-background-color: rgba(0, 0, 0, 0.6);");
    }
}
