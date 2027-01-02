package hu.szamalk.model;

public class GameModel {
    private Location location = Location.TEMPLE;
    private final Inventory inventory = new Inventory();

    public Inventory getInventory() {
        return inventory;
    }

    public Location getLocation() {
        return location;
    }

    public void goToAltar() {
        location = Location.ALTAR;
    }

    public void goToPriestRoom() {
        location = Location.PRIEST_ROOM;
    }

    public void goBack() {
        if (location == Location.PRIEST_ROOM) {
            location = Location.ALTAR;
        } else {
            location = Location.TEMPLE;
        }
    }
}
