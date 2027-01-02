package hu.szamalk.view.puzzle;

import hu.szamalk.view.modal.PictureModal;
import javafx.scene.control.Button;

public class ScalesPuzzleView extends PictureModal {
    private final Button btnCoin = addCoin(12, 53);

    public ScalesPuzzleView() {
        super("Puzzle_Scales.png");
    }

    public Button getBtnCoin() {
        return btnCoin;
    }
}
