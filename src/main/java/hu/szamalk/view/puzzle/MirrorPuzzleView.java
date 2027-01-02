package hu.szamalk.view.puzzle;

import hu.szamalk.view.modal.PictureModal;
import javafx.scene.control.Button;

public class MirrorPuzzleView extends PictureModal {
    private final Button btnCoin = addCoin(37, 70.5);

    public MirrorPuzzleView() {
        super("Puzzle_Mirror_Box.png");
    }

    public Button getBtnCoin() {
        return btnCoin;
    }
}
