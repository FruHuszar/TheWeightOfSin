package hu.szamalk.view.modal;

import hu.szamalk.view.RoomPanel;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;

// A modal showing one picture in a white frame
public abstract class PictureModal extends Modal {
    private static final double BORDER = 6;
    private static final double MAX_SIZE = 0.85;
    private static final double COIN_SIZE = 9; // percent of the picture width

    private final RoomPanel picture;
    private final StackPane frame;

    public PictureModal(String imageName) {
        picture = new RoomPanel("puzzles/" + imageName);
        frame = new StackPane(picture);
        frame.setPadding(new Insets(BORDER));
        frame.setStyle("-fx-background-color: white;");
        getChildren().add(frame);
    }

    // percent of the picture, the same way as on a RoomPanel
    protected Button addHotspot(double x, double y, double width, double height) {
        return picture.addHotspot(x, y, width, height);
    }

    // a placeholder coin: a round red hotspot, x and y in percent of the picture
    protected Button addCoin(double x, double y) {
        Image image = picture.getImage();
        double height = COIN_SIZE * image.getWidth() / image.getHeight();
        Button coin = picture.addHotspot(x, y, COIN_SIZE, height);
        coin.setStyle("-fx-background-color: #b3141c; -fx-background-radius: 1000;"
                + "-fx-border-color: #5c070c; -fx-border-width: 3; -fx-border-radius: 1000;");
        return coin;
    }

    @Override
    protected void layoutChildren() {
        Image image = picture.getImage();
        double scale = Math.min(getWidth() * MAX_SIZE / image.getWidth(), getHeight() * MAX_SIZE / image.getHeight());
        double width = image.getWidth() * scale + 2 * BORDER;
        double height = image.getHeight() * scale + 2 * BORDER;
        frame.resizeRelocate((getWidth() - width) / 2, (getHeight() - height) / 2, width, height);
    }
}
