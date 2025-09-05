package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import model.CharacterSelect;
import model.PlayerCharacter;
import persistence.JsonReader;
import persistence.JsonWriter;

// Application for handling character select and creation
public class CharacterSelectApp {
    private static final String JSON_STORE = "./data/characterSelect.json";
    private Scanner input;
    protected CharacterSelect charSelect;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // Run Character creation app
    // GUI boolean indicates weather the GUI version of the app has been launched
    public CharacterSelectApp(Boolean gui) {
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        if (!gui) {
            runApp();
        } else {
            charSelect = new CharacterSelect();
        }
    }

    // MODIFIES: this
    // EFFECTS: process user input
    // Run app based on how the UI was handled in the "teller app" project from
    // lecture
    public void runApp() {
        boolean keepGoing = true;
        String command = null;

        startUp();

        while (keepGoing) {
            showMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("bye");
    }

    // MODIFIES: this
    // EFFECTS: Intializes characters
    public void startUp() {
        charSelect = new CharacterSelect();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // MODIFIES: this
    // EFFECTS: Processes respective command input by user
    public void processCommand(String command) {
        if (command.equals("a")) {
            newCharacter();
        } else if (command.equals("r")) {
            removeCharacter();
        } else if (command.equals("p")) {
            printCharacters();
        } else if (command.equals("f")) {
            filterCharacters();
        } else if (command.equals("v")) {
            displayCharacter();
        } else if (command.equals("s")) {
            saveCharSel();
        } else if (command.equals("l")) {
            loadCharSel();
        } else {
            System.out.println("Incorrect command");
        }
    }

    // MODIFIES: CharacterSelect, Character
    // EFFECTS: Start making a new character
    public void newCharacter() {
        String name = setupName();
        String charClass = setupClass();
        PlayerCharacter newChar = new PlayerCharacter(name, charClass);
        charSelect.addCharacter(newChar);
        System.out.println("Welcome " + name + "!");
    }

    // MODIFIES: CharacterSelect
    // EFFECTS: Remove given character from list and display new list
    public void removeCharacter() {
        String removeName = null;
        if (charSelect.getCharacters().isEmpty()) {
            System.out.println("No characters to exile!");
            return;
        }

        while (true) {
            printCharacters();
            System.out.println("\nPlease pick the name of the character to be exiled.");
            removeName = input.next();
            if (charSelect.removeCharacter(removeName)) {
                System.out.println(removeName + " has been exiled.");
                break;
            } else {
                System.out.println("There is no character with the name " + removeName + ".");
            }
        }

    }

    // EFFECTS: Print all characters in character select
    public void printCharacters() {

        List<PlayerCharacter> listToPrint = charSelect.getCharacters();
        if (listToPrint.isEmpty()) {
            System.out.println("No characters!");
            return;
        }
        System.out.println("\nAvalible characters:");
        for (PlayerCharacter character : listToPrint) {
            System.out.print(character.getName());
            System.out.print(", ");
        }
    }

    // EFFECTS: Print all characters in character select that are in the resepctive
    // class
    public void filterCharacters() {
        System.out.println("Please choose a class to filter by:");
        String charClass = classPickerHelper();

        List<PlayerCharacter> listToPrint = charSelect.getCharByClass(charClass);
        if (listToPrint.isEmpty()) {
            System.out.println("No characters of this class!");
            return;
        }
        System.out.println("\nAvalible characters:");
        for (PlayerCharacter character : listToPrint) {
            System.out.print(character.getName());
            System.out.print(", ");
        }
    }

    // EFFECTS: Display info of given character
    public void displayCharacter() {
        String displayName;
        if (charSelect.getCharacters().isEmpty()) {
            System.out.println("No characters to display");
            return;
        }

        while (true) {
            printCharacters();
            System.out.println("\nPlease pick a character to display.");
            displayName = input.next();
            if (charSelect.getCharByName(displayName) != null) {
                PlayerCharacter displayCharacter = charSelect.getCharByName(displayName);
                new CharacterApp(displayCharacter, charSelect, false);
                break;
            } else {
                System.out.println("There is no character with the name " + displayName + ".");
            }
        }
    }

    // EFFECTS: Sets up name and checks that the name hasn't
    // already been chosen for another character
    public String setupName() {
        String name = null;
        String potentialName;
        while (name == null) {
            System.out.println("Please choose a name:");
            potentialName = input.next();
            if (charSelect.getCharByName(potentialName) == null) {
                name = potentialName;
            } else {
                System.out.println("A character with this name already exists");
            }
        }

        return name;
    }

    // EFFECTS: Sets up class and ensure a valid class is chosen
    public String setupClass() {
        System.out.println("Please choose a class for your character:");
        String charClass = classPickerHelper();
        System.out.println("\nWonderful, a " + charClass + "!");
        return charClass;
    }

    // EFFECTS: Has user select a class and returns chosen class
    public String classPickerHelper() {
        String charClass = null;
        while (charClass == null) {
            showClasses();
            String potentialClass = input.next();
            if (potentialClass.equals("c")) {
                charClass = "Cleric";
            } else if (potentialClass.equals("f")) {
                charClass = "Fighter";
            } else if (potentialClass.equals("t")) {
                charClass = "Theif";
            } else if (potentialClass.equals("w")) {
                charClass = "Wizard";
            } else {
                System.out.println("Incorrect command. Please try again");
            }
        }

        return charClass;
    }

    // EFFECTS: Print main menu
    public void showMenu() {
        System.out.println("\nMain Menu");
        System.out.println("\ta -> recruit character");
        System.out.println("\tr -> exile character");
        System.out.println("\tp -> print all characters");
        System.out.println("\tf -> filter characters by class");
        System.out.println("\tv -> view character");
        System.out.println("\ts -> save characters");
        System.out.println("\tl -> load characters");
        System.out.println("\tq -> quit");
    }

    // EFFECTS: Print valid classes
    public void showClasses() {
        System.out.println("\tCharacter Classes:");
        System.out.println("\tc -> Cleric");
        System.out.println("\tf -> Fighter");
        System.out.println("\tt -> Theif");
        System.out.println("\tw -> Wizard");
    }

    // EFFECTS: save the charSelect to file
    public void saveCharSel() {
        try {
            jsonWriter.open();
            jsonWriter.write(charSelect);
            jsonWriter.close();
            System.out.println("Everyone was saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: load a charSelect from file
    public void loadCharSel() {
        try {
            charSelect = jsonReader.read();
            System.out.println("Loaded everyone from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
