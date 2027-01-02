package hu.szamalk.view.puzzle;

import hu.szamalk.view.modal.PictureModal;
import javafx.scene.control.Button;

public class CandlePuzzleView extends PictureModal {
    private final Button btnDonationBox;

    public CandlePuzzleView() {
        super("Puzzle_Votive_Stand.png");
        btnDonationBox = addHotspot(46, 62, 33, 27);
    }

    public Button getBtnDonationBox() {
        return btnDonationBox;
    }
}
