package ui;

import java.util.List;
import java.util.Scanner;

import model.CharacterSelect;
import model.Item;
import model.PlayerCharacter;
import model.exception.NoCharWithNameException;
import model.exception.SameCharacterTradeException;

// Application for handling characters
public class CharacterApp {

    private Scanner input;
    protected CharacterSelect characterSelect;
    protected PlayerCharacter playChar;

    // Run character handling app, gui indicates weather gui version is active
    public CharacterApp(PlayerCharacter character, CharacterSelect charSelect, Boolean gui) {
        this.playChar = character;
        this.characterSelect = charSelect;
        if (!gui) {
            runApp();
        }
    }

    // MODIFIES: this
    // EFFECTS: process user input
    public void runApp() {
        String command = null;

        startUp();

        while (true) {
            showMainMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                break;
            } else {
                processMainCommand(command);
            }
        }

        System.out.println("\nreturning to character select...");
    }

    // MODIFIES: this
    // EFFECTS: Processes input by user for main char menu
    public void processMainCommand(String command) {
        if (command.equals("t")) {
            talkToCharacter();
        } else if (command.equals("i")) {
            goToItemMenu();
        } else if (command.equals("x")) {
            giveXP();
        } else {
            System.out.println("Incorrect command");
        }
    }

    // EFFECTS: Displays character info in a conversation format
    public void talkToCharacter() {
        System.out.println("\nHi my name is " + playChar.getName() + "!");
        System.out.println("I am a " + playChar.getCharClass() + ".");
        System.out.println("I have " + playChar.getXP() + " XP.");
        if (playChar.getInventory().isEmpty()) {
            System.out.println("I have no items right now, please give me some, then I can talk more.");
        } else {
            System.out.println("My net worth is: $" + playChar.getInventoryValue());
            System.out.println("My most prized possesion is my " + playChar.getMostValueableItem().getName() + ".");
        }
        System.out.println("Bye!\n");
    }

    // EFFECTS: Displays a seperate item menu
    public void goToItemMenu() {
        String command = null;
        while (true) {
            showItemMenu();
            command = input.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                break;
            } else {
                processItemCommand(command);
            }
        }

        System.out.println("\nReturning to character menu...");
    }

    // MODIFIES: this
    // EFFECTS: Increase character's xp
    public void giveXP() {
        System.out.println("\nPlease enter the amount of XP to give");
        int amount = input.nextInt();
        playChar.addXP(amount);
        System.out.println(playChar.getName() + "'s XP increased by " + amount + "!");
    }

    // MODIFIES: this
    // EFFECTS: Processes input by user for main char menu
    public void processItemCommand(String command) {
        if (command.equals("g")) {
            giveItem();
        } else if (command.equals("d")) {
            deleteItem();
        } else if (command.equals("v")) {
            displayItem();
        } else if (command.equals("t")) {
            transferItem();
        } else if (command.equals("e")) {
            examineItem();
        } else {
            System.out.println("Incorrect command");
        }
    }

    // MODIFIES: this
    // EFFECTS: Create and give character an item
    public void giveItem() {
        System.out.println("\nPlease enter the item's name");
        String itemName = input.next();
        System.out.println("\nPlease write a short description of the item");
        String itemDesc = input.next();
        System.out.println("\nFinally, how much is this item worth?");
        int itemValue = input.nextInt();
        Item addedItem = new Item(itemName, itemDesc, itemValue);
        playChar.addItem(addedItem);
        System.out.println(playChar.getName() + " recieved one " + itemName + ", worth $" + itemValue + ".");
    }

    // MODIFIES: this
    // EFFECTS: delete an item of given name
    public void deleteItem() {
        if (playChar.getInventory().isEmpty()) {
            System.out.println("No items to destroy!");
            return;
        }
        while (true) {
            displayItem();
            System.out.println("\nPlease pick the name of the item to be destroyed.");
            String removeItem = input.next();
            if (playChar.removeItem(removeItem)) {
                System.out.println(removeItem + " has been destroyed.");
                break;
            } else {
                System.out.println("There is no item with the name " + removeItem + ".");
            }
        }
    }

    // EFFECTS: Display all items in inventory
    public void displayItem() {
        List<Item> listToPrint = playChar.getInventory();
        if (listToPrint.isEmpty()) {
            System.out.println("No items!");
            return;
        }
        System.out.println("Items in " + playChar.getName() + "'s inventory.");
        for (Item item : listToPrint) {
            System.out.print(item.getName());
            System.out.print(", ");
        }
    }

    // MODIFIES: this
    // EFFECTS: transfer item between characters 
    public void transferItem() {
        if (characterSelect.getCharacters().size() == 1) {
            System.out.println("No characters to transfer to!");
            return;
        }
        Item selectedItem = selectItem();
        if (selectedItem == null) {
            return;
        } else {
            printCharacters();
            System.out.println("Please pick a character to transfer to.");
            String transferChar = input.next();
            try {
                characterSelect.tradeItem(playChar.getName(), transferChar, selectedItem);
            } catch (NoCharWithNameException e) {
                System.out.println(playChar.getName() + " can't give an item to themself.");
            } catch (SameCharacterTradeException e) {
                System.out.println("There is no character with the name " + transferChar + ".");
            }
        }
    }

    // EFFECTS: Print all characters
    public void printCharacters() {
        List<PlayerCharacter> listToPrint = characterSelect.getCharacters();
        System.out.println("\nAvalible characters:");
        for (PlayerCharacter character : listToPrint) {
            System.out.print(character.getName());
            System.out.print(", ");
        }
    }

    // EFFECTS: Selects an item in character's inventory, if there are no items,
    // return null
    public Item selectItem() {
        if (playChar.getInventory().isEmpty()) {
            System.out.println("No items!");
            return null;
        } else {
            while (true) {
                displayItem();
                System.out.println("\nPlease select an item.");
                String transferItem = input.next();
                for (Item item : playChar.getInventory()) {
                    if (item.getName().equals(transferItem)) {
                        return item;
                    }
                }
                System.out.println("There is no item with the name " + transferItem + ".");
            }
        }
    }

    // EFFECTS: Examine a specific item
    public void examineItem() {
        Item selItem = selectItem();
        System.out.println("\nThis is " + playChar.getName() + "'s " + selItem.getName() + ".");
        System.out.println(selItem.getDesc());
        System.out.println("It is worth: $" + selItem.getValue() + ".");
    }

    // EFFECTS: Print all main menu commands
    public void showMainMenu() {
        System.out.println("\nCharacter Menu");
        System.out.println("\tt -> Talk to character");
        System.out.println("\ti -> Item menu");
        System.out.println("\tx -> Give " + playChar.getName() + " XP.");
        System.out.println("\tq -> Return to character select");
    }

    // EFFECTS: Print all item menu commands
    public void showItemMenu() {
        String name = playChar.getName();
        System.out.println("\nItem Menu");
        System.out.println("\tg -> Give " + name + " an item.");
        System.out.println("\td -> Destroy an item");
        System.out.println("\tv -> View all of " + name + "'s items.");
        System.out.println("\tt -> Transfer an item between characters");
        System.out.println("\te -> Examine a specific item");
        System.out.println("\tq -> Return to character menu");
    }

    // MODIFIES: this
    // EFFECTS: Initializes fields
    public void startUp() {
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

}
