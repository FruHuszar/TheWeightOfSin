# The Weight of Sin: Work log

This file explains the code in the order it was written. 

## Structure

The project follows MVC. Java sources are in `src/main/java/hu/szamalk/`.

```
Program ──creates──> GameModel, GuiView, Controller

user clicks a Button (GuiView / RoomPanel)
   └─> Controller handles the event
         ├─> changes the GameModel
         └─> tells GuiView which view to show
```

- **Model** (`model/`): the state of the game. It knows nothing about JavaFX.
- **View** (`view/`): the window, images and buttons. It imports nothing from the model.
- **Controller** (`controller/`): connects the two.

---

## Project skeleton

### `pom.xml`

The Maven setup: Java 21, UTF-8 sources, and these libraries and plugin.

| Entry | Version | Purpose |
|---|---|---|
| `javafx-controls` | 21.0.5 | The GUI |
| `gson` | 2.15.0 | Reading and writing JSON, for save/load (not used yet) |
| `javafx-maven-plugin` | 0.0.8 | Runs the game with `javafx:run`; main class `hu.szamalk.app.Program` |

### Classes declared, still empty

| File | Declared as | Planned role |
|---|---|---|
| `model/Texts` | class | Hungarian and English texts |
| `model/DonationBox` | implements `Clickable`, `Usable` | Takes the coins |
| `model/interfaces/Clickable` | interface | Something that can be clicked |
| `model/interfaces/Usable` | interface | Something an item can be used on |
| `model/puzzle/Puzzle` | abstract, implements `Clickable` | Common base of puzzles |
| `model/puzzle/SwapPuzzle` | abstract, extends `Puzzle` | Common base of tile-swapping puzzles |
| `model/puzzle/PaintingPuzzle`, `BookshelfPuzzle` | extend `SwapPuzzle` | Swap puzzles |
| `model/puzzle/ScalesPuzzle`, `MirrorPuzzle`, `BirdcagePuzzle`, `CandlePuzzle` | extend `Puzzle` | Individual puzzles |
| `model/puzzle/SkullPuzzle` | extends `Puzzle`, implements `Usable` | Teeth are used on the skull |
| `model/save/SaveManager`, `SaveData` | class | Saving to and loading from JSON |
| `view/modal/SettingsModal` | extends `Modal` | Language settings |

---

## Starting the program

### `app/Program`

The entry point.

**`main(String[] args)`**
Starts JavaFX with `Platform.startup(...)`, then creates the model, the view and the controller. JavaFX windows can only be created after it has started, on its own thread, which is why the three objects are created inside `startup`. It plays the role of `SwingUtilities.invokeLater` in Swing. `Program` does not extend `Application`, which is in many fx tutorial, because I wanted to stay as close to the classroom material as I could.

---

## The three views and moving between them

| From | Click | To |
|---|---|---|
| Temple | the altar | Altar close-up |
| Altar close-up | the left door | Priest room |
| Priest room | back arrow `▼` | Altar close-up |
| Altar close-up | back arrow `▼` | Temple |

### `model/Location`

An enum of the places the player can be: `TEMPLE`, `ALTAR` (the close-up) and `PRIEST_ROOM`.

### `model/GameModel`

Holds the current location. A new game starts at `TEMPLE`.

| Method | What it does |
|---|---|
| `getLocation()` | Returns where the player is |
| `goToAltar()` | Sets the location to `ALTAR` |
| `goToPriestRoom()` | Sets the location to `PRIEST_ROOM` |
| `goBack()` | One step back: from `PRIEST_ROOM` to `ALTAR`, otherwise to `TEMPLE` |

### `view/RoomPanel`

One view of the game: a background picture with invisible clickable areas ("hotspots") on top. It extends `Pane`. There is one `RoomPanel` object per view.

**How it works:** a hotspot is a transparent `Button` whose position and size are stored as **percentages of the picture**, not as pixels. Every time the panel changes size, the picture is scaled to fit and the buttons are recalculated from those percentages, so they stay on the same object in the picture.

| Member | What it is |
|---|---|
| `background` | The `ImageView` showing the picture |
| `hotspots` | All hotspots added to this panel |

**`RoomPanel(String imagePath)`**
Loads the picture at the given path inside `src/main/resources/images/` (for example `scenes/Temple.png`) and adds it as the bottom layer.

**`addHotspot(double x, double y, double width, double height)`**
Creates a transparent button with a hand cursor, adds it over the picture and remembers its percentages. `x` and `y` are the top left corner. Returns the button, so the view can hand it to the controller. It does not position the button itself; `layoutChildren()` does.

**`getImage()`**
Returns the picture, so that a modal can read its size.

**`layoutChildren()`**
Overridden from `Pane`. JavaFX calls it whenever the panel needs to be laid out again, for example after resizing or maximizing the window.

1. `scale` is the smaller of *panel width / picture width* and *panel height / picture height*. Using the smaller one keeps the whole picture visible without stretching it.
2. The picture is centred. `left` and `top` are the width of the empty (black) bars.
3. Each button is placed at `left + imageWidth * x / 100`, and the same way for the other three values.

**`Hotspot` (private inner class)**
Keeps one button together with its four percentages.

### `view/GuiView`

The game window. It extends `Stage`, as a Swing view extends `JFrame`.

| Field | What it is |
|---|---|
| `root` | `StackPane` that holds what is currently visible |
| `templePanel`, `altarPanel`, `priestRoomPanel` | The three views |
| `btnAltar` | Hotspot on the altar in the temple |
| `btnDoor` | Hotspot on the left door in the close-up |
| `btnBack` | The back arrow, shared by the close-up and the priest room |

**`GuiView()`**
Styles the back button and places it at the bottom middle of the window, shows the temple, then sets up and opens the window: title, black background, 1120 × 630 starting size, 640 × 400 minimum size.

| Method | What it does |
|---|---|
| `showTemple()` | Shows the temple, without a back arrow |
| `showAltar()` | Shows the close-up and the back arrow |
| `showPriestRoom()` | Shows the priest room and the back arrow |
| `getBtnAltar()`, `getBtnDoor()`, `getBtnBack()` | Give the controller the buttons to attach events to |

### `controller/Controller`

Connects `GameModel` and `GuiView`.

**`Controller(GameModel gameModel, GuiView guiView)`**
Stores both and gives each of the three buttons an action, written as an anonymous `EventHandler` class (the counterpart of Swing's `ActionListener`). Each action changes the model, then calls `refreshView()`.

**`refreshView()`** (private)
Reads the location from the model and calls the matching `show...()` method of the view.

---

## Resizable window

- `RoomPanel`: pixel positions were replaced by percentages, and `layoutChildren()` and `Hotspot` were added.
- `GuiView`: the window became resizable (so the maximize button works), `root` became a `StackPane`, and hotspot values became percentages.

---

## Modals

A modal is a pop-up over the current view: the window is darkened, and a picture appears in the middle with a white border. A click on the dark area closes it. A click on the picture or the border does not.

| View | Clicked object | Modal |
|---|---|---|
| Temple | mirror and box (bottom right) | `MirrorPuzzleView` |
| Altar close-up | scales | `ScalesPuzzleView` |
| Altar close-up | gold shrine beside the scales | `SkullPuzzleView` |
| Altar close-up | candle stand (right niche) | `CandlePuzzleView` |
| Candle stand modal | donation box | `DonationBoxModal`, on top of the candle stand |
| Priest room | painting | `PaintingPuzzleView` |
| Priest room | bookshelf | `BookshelfPuzzleView` |
| Priest room | birdcage | `BirdcagePuzzleView` |

Class hierarchy:

```
StackPane
└─ Modal (abstract)            darkened background
   ├─ SettingsModal            still empty
   └─ PictureModal (abstract)  white frame, picture, hotspots
      ├─ DonationBoxModal
      └─ the seven *PuzzleView classes
```

### `view/modal/Modal`

The abstract base of every pop-up. It extends `StackPane`.

**`Modal()`**
Gives the layer a half-transparent black background. The layer covers the whole window, so nothing under it can be clicked.

### `view/modal/PictureModal`

An abstract `Modal` that shows one picture from `images/puzzles/`. The picture is held in a `RoomPanel`, so hotspots work inside a modal the same way as in a view.

**`PictureModal(String imageName)`**
Creates the `RoomPanel` and puts it in a white frame with a 6 px border.

**`addHotspot(double x, double y, double width, double height)`** (protected)
Adds a hotspot to the picture, in percentages. Only subclasses use it.

**`layoutChildren()`**
Sizes the frame so the picture fits within 85% of the window without stretching, and centres it. It runs again whenever the window changes size.

### `view/puzzle/*PuzzleView`

Seven classes that extend `PictureModal`. Each constructor passes its own picture file to `super(...)`. No puzzle logic yet.

`CandlePuzzleView` also has a hotspot on the donation box.

| Method | What it does |
|---|---|
| `getBtnDonationBox()` | Gives the controller the donation box button |

### `view/modal/DonationBoxModal`

A `PictureModal` with the donation box picture.

### Additions to `view/GuiView`

New fields: one object for each of the eight modals, and a hotspot button for each of the seven puzzles.

| Method | What it does |
|---|---|
| `openModal(Modal modal)` | Puts the modal on top of what is visible |
| `closeModal(Modal modal)` | Removes it |
| `getModals()` | All eight modals |
| `getBtnPainting()`, `getBtnBookshelf()`, ... | The seven puzzle hotspots |
| `getPaintingView()`, `getBookshelfView()`, ..., `getDonationBoxView()` | The eight modals one by one |

### Additions to `controller/Controller`

**`opensModal(Button button, Modal modal)`** (private)
Makes the button open the modal.

**`closesOnOutsideClick(Modal modal)`** (private)
Closes the modal when the click lands on the dark layer itself.

---

## Inventory

Seven square slots below each other, in a column right of the picture. The column stays visible while a modal is open. A click on a coin removes it from the picture and puts it in the inventory. All items of one kind share one slot, and from 2 pieces the number is written in the corner of the slot.

Placeholder coins (red circles) are in three modals:

| View | Modal |
|---|---|
| Temple | `MirrorPuzzleView` |
| Altar close-up | `ScalesPuzzleView` |
| Priest room | `BirdcagePuzzleView` |

### `model/item/Item`, `Coin`, `Tooth`

`Item` is the abstract base with one abstract method, `getName()`. `Coin` returns `"coin"`, `Tooth` returns `"tooth"`.

### `model/Inventory`

Holds how many there are of each item. It is a `LinkedHashMap` from item name to count, so the slots follow the order of pickup.

| Method | What it does |
|---|---|
| `add(Item item)` | Raises the count of that item by one |
| `getStacks()` | Returns the names and counts |

`GameModel` creates the one `Inventory` and returns it with `getInventory()`.

### `view/InventoryPanel`

The column of slots. It extends `Pane`.

**`InventoryPanel()`**
Creates the 7 empty slots.

**`showItem(int index, String name, int count)`**
Draws a circle in the given slot (red for a coin, ivory otherwise) and the count if it is 2 or more.

**`layoutChildren()`**
Places the slots below each other, centred. A slot is at most 64 px and gets smaller in a low window.

### Coins in the modals

**`addCoin(double x, double y)`** (protected, `PictureModal`)
Adds a hotspot that is drawn as a round red coin. `x` and `y` are percentages of the picture; the width is 9% of the picture width.

Each of the three modals has `getBtnCoin()` to give the controller its coin.

### Additions to `view/GuiView`

A `BorderPane` holds the inventory on the right and the views in the middle. The starting width is 1196. `getInventoryPanel()` returns the panel.

### Additions to `controller/Controller`

**`collectsCoin(Button coin)`** (private)
On click: hides the coin, adds a `Coin` to the inventory and calls `refreshInventory()`.

**`refreshInventory()`** (private)
Shows every stack of the model in the next slot.

---

## Adding a clickable area

1. The hotspot is created on a panel in `GuiView`, for example `templePanel.addHotspot(x, y, width, height)`, in percentages of the picture.
2. `GuiView` gets a getter for the button.
3. `Controller` attaches the action, for a modal with `opensModal(...)`.

A percentage is the pixel position divided by the picture's width (for `x` and `width`) or height (for `y` and `height`), times 100.
