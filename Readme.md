# The Weight of Sin -- DEMO

## Project Overview

The Weight of Sin is a point-and-click psychological horror escape game inspired by the seven deadly sins. Each room represents a different sin, which the player must overcome by practising its opposing virtue.

The game is developed using Java and JavaFX, featuring interactive environments, puzzle-solving mechanics and visual storytelling.

## Demo — Greed

- **Sin:** Greed (Avaritia)
- **Virtue:** Generosity (Caritas)
- **Location:** A richly gilded church and the small priest's room next to it
- **Objective:** Collect seven golden coins and donate them to escape.
- **Number of views:** 3 (temple, temple close-up, priest's room)
- **Number of puzzles:** 7

## Gameplay

The player moves between three views. Clicking the altar or the door enters a view, and a small back arrow (usually at the bottom middle) returns.

Clicking on interactive objects opens a detailed view, allowing the player to examine objects, discover clues and solve puzzles.

Each completed puzzle grants access to a physically hidden golden coin. The player must manually collect each coin before it is added to their inventory.

The puzzles can be completed in any order.

## Views

| View | How to get there | Puzzles and objects |
|------|------------------|---------------------|
| Temple | Starting view | Altar (leads to the close-up) |
| Temple close-up | Click the altar | Scales, skull, mirror and jewellery box, candles, donation box, door to the priest's room |
| Priest's room | Click the door in the close-up | Painting, bookshelf, birdcage, desk |

## Inventory

The player can carry golden coins and the skull's missing teeth.

## Puzzles

### 1. The Shattered Portrait

A damaged painting hangs on the wall, divided into several misplaced pieces.

**Mechanics:**
- The painting is divided into a grid of shuffled pieces.
- The player selects two pieces to swap their positions.
- The puzzle is completed when every piece is in its correct position.

**Reward:**
The frame tilts forward, causing a golden coin to fall from behind the painting onto the floor.

---

### 2. The Golden Scales

An antique golden scale sits on the altar alongside several weighted objects.

**Mechanics:**
- Each object has a different weight.
- The player can place objects on either side of the scale.
- The scale visually responds to weight differences.
- The puzzle is completed when all objects are distributed equally between the two sides by weight.

**Reward:**
A hidden drawer in the wooden base of the scales opens, revealing a golden coin.

---

### 3. The Skull

A human skull with several missing teeth rests on a shelf.

**Mechanics:**
- The player must explore the room to locate the missing teeth.
- Collected teeth are stored in the inventory.
- Each tooth has a unique shape corresponding to a specific socket.
- The player must insert every tooth into its correct position.

**Reward:**
The skull's jaw drops open, causing a golden coin to roll out of its mouth.

---

### 4. The Mirror

An antique mirror is covered in a thick layer of dirt. A locked jewellery box sits nearby.

**Mechanics:**
- The player uses their mouse to wipe away the dirt.
- A reversed four-digit combination is revealed underneath.
- The player must decipher the combination.
- The correct code must be entered into the jewellery box's lock.

**Reward:**
The jewellery box opens, revealing a golden coin inside.

---

### 5. The Bookshelf

An old bookshelf contains several misplaced books with fragments of an illustration on their spines.

**Mechanics:**
- The player can rearrange the books by swapping their positions.
- The book spines must form a complete illustration.
- Once the correct arrangement is achieved, one of the books protrudes from the shelf.
- The player can interact with the protruding book.

**Reward:**
Opening the book reveals a hollow compartment containing a golden coin.

---

### 6. The Locked Cage

An ornate birdcage holds a golden coin, visibly trapped inside.

**Mechanics:**
- The cage is secured by a mechanical lock containing several movable pins.
- Each pin can be raised or lowered independently.
- An engraving hidden somewhere in the room indicates the correct pin heights.
- The player must adjust all pins to their corresponding positions.

**Reward:**
The lock releases, allowing the player to open the cage and retrieve the golden coin.

---

### 7. The Extinguished Candles

Nine candles are arranged in a 3x3 formation on a stone altar.

**Mechanics:**
- Each candle can be either lit or extinguished.
- Clicking a candle toggles its current state.
- The candles directly above, below, left and right of the selected candle also change their states.
- Diagonally adjacent candles remain unaffected.
- The objective is to extinguish all nine candles simultaneously.
- The player can reset the puzzle to its original state.

**Reward:**
The central candleholder sinks into the altar, activating a hidden mechanism that reveals a compartment containing a golden coin.

## Final Objective — The Offering

Once all seven golden coins have been collected, the player must return to the donation box in the temple.

The donation box carries a Latin inscription (John 12:5):

> Quare hoc unguentum non veniit trecentis denariis, et datum est egenis?

The offering is accompanied by this verse:

> Seven treasures bind thy soul.  
> Seven offerings make thee whole.  
> What thou surrenderest shall set thee free.  
> For greed shall find no home in thee.

The player must donate each coin individually. 

- A counter above the donation box shows how many out of the 7 has been donated.
- Each donated coin is removed from the inventory.
- Once all seven coins have been donated, the final seal breaks.
- The exit door unlocks, allowing the player to escape.

The player defeats Greed by demonstrating Generosity.

## Core Features

- Point-and-click gameplay
- Exploration across three views
- Save and load (JSON)
- Settings with Hungarian and English language
- Interactive environmental objects
- Seven unique puzzles
- Inventory management
- Collectible golden coins
- Environmental storytelling
- Puzzle state management
- Object interaction animations
- Atmospheric sound effects
- Horror-themed visual effects
- Multiple puzzle completion orders

## Atmospheric Elements

- Flickering candlelight
- Creaking wooden furniture
- Unsettling religious imagery
- Mechanical clicking sounds
- Ambient background music
- Environmental changes based on player progression

## Technologies

- **Programming Language:** Java
- **GUI Framework:** JavaFX
- **Build Tool:** Maven
- **Architecture:** MVC (Model-View-Controller)
- **IDE:** IntelliJ IDEA

## Project Structure

```
hu.szamalk
├─ app/          Program
├─ controller/   Controller
├─ model/        GameModel, Inventory, Location, DonationBox, Texts
│  ├─ interfaces/  Clickable, Usable
│  ├─ item/        Item, Coin, Tooth
│  ├─ puzzle/      Puzzle, SwapPuzzle and the seven puzzles
│  └─ save/        SaveManager, SaveData
└─ view/         GuiView, RoomPanel, InventoryPanel
   ├─ modal/       Modal, SettingsModal
   └─ puzzle/      one view per puzzle
```

## Future Expansion

The full version of the game could feature seven individual chambers, each representing one of the seven deadly sins and its opposing virtue.

| Sin | Latin | Opposing Virtue |
|-----|-------|-----------------|
| Pride | Superbia | Humility |
| Greed | Avaritia | Generosity |
| Lust | Luxuria | Chastity |
| Envy | Invidia | Kindness |
| Gluttony | Gula | Temperance |
| Wrath | Ira | Patience |
| Sloth | Acedia | Diligence |

Each chamber would introduce its own environment, story, puzzles and unique escape mechanics related to its respective sin.
