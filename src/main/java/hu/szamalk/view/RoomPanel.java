package hu.szamalk.view;

import java.util.ArrayList;
import java.util.List;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class RoomPanel extends Pane {
    private final ImageView background;
    private final List<Hotspot> hotspots = new ArrayList<>();

    public RoomPanel(String imagePath) {
        background = new ImageView(new Image(getClass().getResourceAsStream("/images/" + imagePath)));
        background.setSmooth(true);
        getChildren().add(background);
    }

    // x, y, width, height: percent of the background image
    public Button addHotspot(double x, double y, double width, double height) {
        Button button = new Button();
        button.setStyle("-fx-background-color: transparent;");
        button.setCursor(Cursor.HAND);
        button.setFocusTraversable(false);
        getChildren().add(button);
        hotspots.add(new Hotspot(button, x, y, width, height));
        return button;
    }

    public Image getImage() {
        return background.getImage();
    }

    // Runs every time the panel changes size
    @Override
    protected void layoutChildren() {
        Image image = background.getImage();
        double scale = Math.min(getWidth() / image.getWidth(), getHeight() / image.getHeight());
        double imageWidth = image.getWidth() * scale;
        double imageHeight = image.getHeight() * scale;
        double left = (getWidth() - imageWidth) / 2;
        double top = (getHeight() - imageHeight) / 2;

        background.setFitWidth(imageWidth);
        background.setFitHeight(imageHeight);
        background.relocate(left, top);

        for (Hotspot hotspot : hotspots) {
            hotspot.button.resizeRelocate(
                    left + imageWidth * hotspot.x / 100,
                    top + imageHeight * hotspot.y / 100,
                    imageWidth * hotspot.width / 100,
                    imageHeight * hotspot.height / 100);
        }
    }

    private static class Hotspot {
        private final Button button;
        private final double x, y, width, height;

        private Hotspot(Button button, double x, double y, double width, double height) {
            this.button = button;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
}
