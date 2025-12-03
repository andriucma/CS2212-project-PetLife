# Pet Life Game — README

## Description
Pet Life is a Java game that simulates caring for a virtual pet.
Players can feed, play with, and manage their pet while keeping track of stats like happiness and health.
Our game includes an arcade with three games, a save/load system, background music with toggleable volume and mute options, as well as password-protected parental controls to manage playtime and revive pets.

## Required Libraries & Tools
- **Java Development Kit (JDK) 17+**
- **Gson 2.10.1** — for reading/writing JSON files (`settings.json`, `parentalControls.json`, `save1.json`, `save2.json`, `save3.json`)
- **Swing** (built into Java) — for GUI development

## Running the Compiled Software

To run the program navigate to the main folder of the project called group70
Run command "java -jar BuiltGamePetLife.jar" to run the program
If you would like to run it from the source code just run Start.java
This file is located in the relative path "src\main\java\org\group70\Start.java"

## File Formatting
All code is stored in the path 'src/main/java/org/group70/jsonfiles/'. Game information is stored in parental.json and settings.json. Music for the game is stored at 'src/main/java/org/group70/game_theme.wav'.

## User Guide
### Main Menu Options:
- **New Game**: Start a new pet profile
- **Load Game**: Select from three save slots then Pet Game Screen -> Arcade and other screens
- **Tutorial**: Learn how to play the game
- **Parental Controls**: Access controls to set playtime limits and revive pets
- **Exit**: Quit the game

### Settings Panel:
- Toggle on and off background music
- Adjust game volume
- Settings are saved using a save button to `settings.json` in the panel

## Passwords & Account Info
- **Parental Controls hardcoded password:** `password`

## Accessing Parental Controls
- Navigate from Main Menu → Parental Controls
- Enter the password when prompted
- Allows setting max playtime, reviving pets, and viewing statistics
- Data saved in `parentalControls.json`

## Save slots
- There is three different save slots for this game.
- Each one has it's own JSON file called `save1.json` , `save2.json` and `save3.json`

## Keybinds
- S to put the pet to sleep
- F to feed the pet
- G to give a gift to the pet
- V to take the pet to the vet
- P to play with the pet
- E to Exercise with your pet
- A to go to the arcade
- Ctrl + P to pause the game
- Ctrl + S to save the game
- ESC to go to the main menu


## Image Sources
https://www.dreamstime.com/illustration/cartoon-stone-texture.html
https://www.vecteezy.com/free-vector/food-bowl-icon
https://www.rawpixel.com/search/bomb%20cartoon?page=1&path=_topics&sort=curated
https://www.flaticon.com/free-icon/gift_6664427

## Music Source
https://www.youtube.com/watch?v=HUCjaaQR6cs 