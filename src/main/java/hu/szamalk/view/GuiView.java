package hu.szamalk.view;

import hu.szamalk.view.modal.DonationBoxModal;
import hu.szamalk.view.modal.Modal;
import hu.szamalk.view.puzzle.BirdcagePuzzleView;
import hu.szamalk.view.puzzle.BookshelfPuzzleView;
import hu.szamalk.view.puzzle.CandlePuzzleView;
import hu.szamalk.view.puzzle.MirrorPuzzleView;
import hu.szamalk.view.puzzle.PaintingPuzzleView;
import hu.szamalk.view.puzzle.ScalesPuzzleView;
import hu.szamalk.view.puzzle.SkullPuzzleView;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GuiView extends Stage {
    private final StackPane root = new StackPane();
    private final InventoryPanel inventoryPanel = new InventoryPanel();

    private final RoomPanel templePanel = new RoomPanel("scenes/Temple.png");
    private final RoomPanel altarPanel = new RoomPanel("scenes/CloserTemple.png");
    private final RoomPanel priestRoomPanel = new RoomPanel("scenes/PriestRoom.png");

    private final Button btnAltar = templePanel.addHotspot(32.5, 51.2, 35.2, 26.5);
    private final Button btnDoor = altarPanel.addHotspot(13.9, 49.6, 8.8, 29.6);
    private final Button btnBack = new Button("▼");

    private final PaintingPuzzleView paintingView = new PaintingPuzzleView();
    private final BookshelfPuzzleView bookshelfView = new BookshelfPuzzleView();
    private final BirdcagePuzzleView birdcageView = new BirdcagePuzzleView();
    private final ScalesPuzzleView scalesView = new ScalesPuzzleView();
    private final SkullPuzzleView skullView = new SkullPuzzleView();
    private final MirrorPuzzleView mirrorView = new MirrorPuzzleView();
    private final CandlePuzzleView candleView = new CandlePuzzleView();
    private final DonationBoxModal donationBoxView = new DonationBoxModal();

    private final Button btnPainting = priestRoomPanel.addHotspot(26.9, 23, 11.6, 24.8);
    private final Button btnBookshelf = priestRoomPanel.addHotspot(42.3, 13, 21.8, 53.1);
    private final Button btnBirdcage = priestRoomPanel.addHotspot(48.9, 70.6, 10.1, 18.1);
    private final Button btnScales = altarPanel.addHotspot(43, 54.5, 6.3, 9.9);
    private final Button btnSkull = altarPanel.addHotspot(54.2, 56.6, 3.1, 7.3);
    private final Button btnMirror = templePanel.addHotspot(73.5, 67.1, 14.6, 32.9);
    private final Button btnCandle = altarPanel.addHotspot(66.9, 53.1, 9.6, 22.2);

    public GuiView() {
        btnBack.setPrefSize(56, 32);
        StackPane.setAlignment(btnBack, Pos.BOTTOM_CENTER);
        StackPane.setMargin(btnBack, new Insets(0, 0, 12, 0));
        btnBack.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5); -fx-text-fill: white;");
        btnBack.setCursor(Cursor.HAND);
        btnBack.setFocusTraversable(false);

        showTemple();

        setTitle("The Weight of Sin");
        root.setStyle("-fx-background-color: black;");
        BorderPane window = new BorderPane(root);
        window.setRight(inventoryPanel);
        setScene(new Scene(window, 1196, 630));
        setMinWidth(640);
        setMinHeight(400);
        show();
    }

    public void showTemple() {
        root.getChildren().setAll(templePanel);
    }

    public void showAltar() {
        root.getChildren().setAll(altarPanel, btnBack);
    }

    public void showPriestRoom() {
        root.getChildren().setAll(priestRoomPanel, btnBack);
    }

    public void openModal(Modal modal) {
        root.getChildren().add(modal);
    }

    public void closeModal(Modal modal) {
        root.getChildren().remove(modal);
    }

    public List<Modal> getModals() {
        return List.of(paintingView, bookshelfView, birdcageView, scalesView, skullView, mirrorView, candleView, donationBoxView);
    }

    public InventoryPanel getInventoryPanel() {
        return inventoryPanel;
    }

    public Button getBtnAltar() {
        return btnAltar;
    }

    public Button getBtnDoor() {
        return btnDoor;
    }

    public Button getBtnBack() {
        return btnBack;
    }

    public Button getBtnPainting() {
        return btnPainting;
    }

    public Button getBtnBookshelf() {
        return btnBookshelf;
    }

    public Button getBtnBirdcage() {
        return btnBirdcage;
    }

    public Button getBtnScales() {
        return btnScales;
    }

    public Button getBtnSkull() {
        return btnSkull;
    }

    public Button getBtnMirror() {
        return btnMirror;
    }

    public Button getBtnCandle() {
        return btnCandle;
    }

    public PaintingPuzzleView getPaintingView() {
        return paintingView;
    }

    public BookshelfPuzzleView getBookshelfView() {
        return bookshelfView;
    }

    public BirdcagePuzzleView getBirdcageView() {
        return birdcageView;
    }

    public ScalesPuzzleView getScalesView() {
        return scalesView;
    }

    public SkullPuzzleView getSkullView() {
        return skullView;
    }

    public MirrorPuzzleView getMirrorView() {
        return mirrorView;
    }

    public CandlePuzzleView getCandleView() {
        return candleView;
    }

    public DonationBoxModal getDonationBoxView() {
        return donationBoxView;
    }
}
