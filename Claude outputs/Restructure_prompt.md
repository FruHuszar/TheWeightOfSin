# Task: restructure "The Weight of Sin" (Java 21, JavaFX, Maven, MVC)

## Goal
Replace the partner's four-wall class layout with one for three views (temple, temple close-up, priest's room).
It should show MVC, abstract classes, interfaces and GUI, without overcomplicating.

## Decisions
- Navigation: click the altar or the door to enter a view; a small back arrow (usually bottom middle) returns.
- All 7 puzzles. Inventory items: coins and teeth only.
- Save/load to JSON and a HU/EN settings modal are part of the demo.
- GUI written in Java code, no FXML. Renders are placeholders and are not changed.

## Rules
- Declarations only: class / abstract class / interface / enum with the needed extends and implements.
- No fields, methods or main. Only exception: whatever is strictly needed to compile.
- Add only JavaFX to pom.xml. No commits, no changes to .git or .idea.

## Structure (hu.szamalk)
- app: Program extends Application
- controller: Controller
- model: GameModel, Inventory, Location (enum), DonationBox (Clickable, Usable), Texts
- model.interfaces: Clickable, Usable
- model.item: Item (abstract), Coin, Tooth
- model.puzzle: Puzzle (abstract, Clickable), SwapPuzzle (abstract), PaintingPuzzle, BookshelfPuzzle,
  ScalesPuzzle, SkullPuzzle (Usable), MirrorPuzzle, BirdcagePuzzle, CandlePuzzle
- model.save: SaveManager, SaveData
- view: GuiView, RoomPanel, InventoryPanel
- view.modal: Modal (abstract), SettingsModal
- view.puzzle: one ...PuzzleView per puzzle, extends Modal

## Resources
- images/scenes: Temple.png, CloserTemple.png, PriestRoom.png (renamed from "Inner Room.png")
- images/puzzles: Puzzle_*.png
- images/reference: the click example .jpg and Rose_light.jfif

## Finish
1. Compile with Maven before copying back.
2. Write to the project, then remove the old files (ask permission first).
3. Update Readme.md to the three views.
