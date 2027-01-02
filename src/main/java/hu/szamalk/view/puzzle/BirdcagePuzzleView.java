package hu.szamalk.view.puzzle;

import hu.szamalk.view.modal.PictureModal;
import javafx.scene.control.Button;

public class BirdcagePuzzleView extends PictureModal {
    private final Button btnCoin = addCoin(36, 54);

    public BirdcagePuzzleView() {
        super("Puzzle_Birdcage.png");
    }

    public Button getBtnCoin() {
        return btnCoin;
    }
}
