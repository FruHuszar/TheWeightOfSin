package hu.szamalk.view;

import java.util.ArrayList;
import java.util.List;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class InventoryPanel extends Pane {
    private static final int SLOT_COUNT = 7;
    private static final double MAX_SLOT_SIZE = 64;
    private static final double GAP = 6;

    private final List<StackPane> slots = new ArrayList<>();

    public InventoryPanel() {
        setPrefWidth(MAX_SLOT_SIZE + 2 * GAP);
        setStyle("-fx-background-color: #151515;");
        for (int i = 0; i < SLOT_COUNT; i++) {
            StackPane slot = new StackPane();
            slot.setStyle("-fx-background-color: #262626; -fx-border-color: #8a7a55; -fx-border-width: 2;");
            slots.add(slot);
            getChildren().add(slot);
        }
    }

    public void showItem(int index, String name, int count) {
        StackPane slot = slots.get(index);

        Circle icon = new Circle();
        icon.radiusProperty().bind(slot.widthProperty().multiply(0.3));
        icon.setFill(Color.web(name.equals("coin") ? "#b3141c" : "#eee6d0"));

        // the number only appears from 2 pieces
        Label amount = new Label(count > 1 ? String.valueOf(count) : "");
        amount.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 16; -fx-padding: 0 4 0 0;");
        StackPane.setAlignment(amount, Pos.BOTTOM_RIGHT);

        slot.getChildren().setAll(icon, amount);
    }

    // seven squares below each other, smaller if the window is low
    @Override
    protected void layoutChildren() {
        double size = Math.min(MAX_SLOT_SIZE, (getHeight() - GAP * (SLOT_COUNT + 1)) / SLOT_COUNT);
        double left = (getWidth() - size) / 2;
        double top = (getHeight() - SLOT_COUNT * size - (SLOT_COUNT - 1) * GAP) / 2;

        for (int i = 0; i < SLOT_COUNT; i++) {
            slots.get(i).resizeRelocate(left, top + i * (size + GAP), size, size);
        }
    }
}
