package hu.szamalk.controller;

import hu.szamalk.model.GameModel;
import hu.szamalk.model.item.Coin;
import hu.szamalk.view.GuiView;
import hu.szamalk.view.modal.Modal;
import java.util.Map;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;

public class Controller {
    private final GameModel gameModel;
    private final GuiView guiView;

    public Controller(GameModel gameModel, GuiView guiView) {
        this.gameModel = gameModel;
        this.guiView = guiView;

        guiView.getBtnAltar().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                gameModel.goToAltar();
                refreshView();
            }
        });
        guiView.getBtnDoor().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                gameModel.goToPriestRoom();
                refreshView();
            }
        });
        guiView.getBtnBack().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                gameModel.goBack();
                refreshView();
            }
        });

        opensModal(guiView.getBtnPainting(), guiView.getPaintingView());
        opensModal(guiView.getBtnBookshelf(), guiView.getBookshelfView());
        opensModal(guiView.getBtnBirdcage(), guiView.getBirdcageView());
        opensModal(guiView.getBtnScales(), guiView.getScalesView());
        opensModal(guiView.getBtnSkull(), guiView.getSkullView());
        opensModal(guiView.getBtnMirror(), guiView.getMirrorView());
        opensModal(guiView.getBtnCandle(), guiView.getCandleView());
        opensModal(guiView.getCandleView().getBtnDonationBox(), guiView.getDonationBoxView());

        collectsCoin(guiView.getMirrorView().getBtnCoin());
        collectsCoin(guiView.getScalesView().getBtnCoin());
        collectsCoin(guiView.getBirdcageView().getBtnCoin());

        for (Modal modal : guiView.getModals()) {
            closesOnOutsideClick(modal);
        }
    }

    private void opensModal(Button button, Modal modal) {
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                guiView.openModal(modal);
            }
        });
    }

    private void collectsCoin(Button coin) {
        coin.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                coin.setVisible(false);
                gameModel.getInventory().add(new Coin());
                refreshInventory();
            }
        });
    }

    private void closesOnOutsideClick(Modal modal) {
        modal.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                // only the dark area, not the picture or its frame
                if (event.getTarget() == modal) {
                    guiView.closeModal(modal);
                }
            }
        });
    }

    private void refreshInventory() {
        int slot = 0;
        for (Map.Entry<String, Integer> stack : gameModel.getInventory().getStacks().entrySet()) {
            guiView.getInventoryPanel().showItem(slot, stack.getKey(), stack.getValue());
            slot++;
        }
    }

    private void refreshView() {
        switch (gameModel.getLocation()) {
            case TEMPLE -> guiView.showTemple();
            case ALTAR -> guiView.showAltar();
            case PRIEST_ROOM -> guiView.showPriestRoom();
        }
    }
}
