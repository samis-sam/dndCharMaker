package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.*;

import model.CharacterSelect;
import model.Item;
import model.PlayerCharacter;
import model.exception.NoCharWithNameException;
import model.exception.SameCharacterTradeException;

// GUI version of character app, contains Jframe submenu
public class CharacterAppGUI extends CharacterApp implements ActionListener {
    private JPanel mainPanel;
    private JPanel subPanel;
    private JLabel chatBox;
    private ImageIcon inventoryicon;

    // EFFECTS: Launches character sub panel
    public CharacterAppGUI(PlayerCharacter character, CharacterSelect charSelect, JPanel subPanel) {
        super(character, charSelect, true);
        mainPanel = subPanel;
        intialize();
    }

    // MODIFIES: this
    // EFFECTS: Initializes the subPanel
    public void intialize() {
        mainPanel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 15));
        mainPanel.setBackground(Color.white);

        subPanel = new JPanel();
        subPanel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 15));
        subPanel.setBackground(Color.lightGray);
        subPanel.setPreferredSize(new Dimension(320, 720));
        mainPanel.add(subPanel, BorderLayout.WEST);
        intializeComponents();
        drawCharacter();
    }

    // MODIFIES: this
    // EFFECTS: Initializes the buttons and labels
    public void intializeComponents() {
        JLabel characterName = new JLabel(playChar.getName());
        characterName.setForeground(Color.WHITE);
        subPanel.add(characterName);

        JButton talkButton = new JButton("Talk to character");
        subPanel.add(talkButton);
        talkButton.addActionListener(this);

        JButton xpButton = new JButton("Give XP");
        subPanel.add(xpButton);
        xpButton.addActionListener(this);

        intializeItemMenu();

        chatBox = new JLabel("Hello!");
        chatBox.setForeground(Color.WHITE);
        subPanel.add(chatBox);
    }

    // EFFECTS: Initialize all buttons related to items
    public void intializeItemMenu() {
        JButton giveItemButton = new JButton("Give item");
        subPanel.add(giveItemButton);
        giveItemButton.addActionListener(this);

        JButton destroyItemButton = new JButton("Destroy item");
        subPanel.add(destroyItemButton);
        destroyItemButton.addActionListener(this);

        JButton viewItemsButton = new JButton("View all items");
        subPanel.add(viewItemsButton);
        viewItemsButton.addActionListener(this);

        JButton tradeItemButton = new JButton("Trade item");
        subPanel.add(tradeItemButton);
        tradeItemButton.addActionListener(this);

        JButton examineItemButton = new JButton("Examine item");
        subPanel.add(examineItemButton);
        examineItemButton.addActionListener(this);
    }

    // EFFECTS: Draw Character according to playChar class
    public void drawCharacter() {
        ImageIcon classIcon = null;
        if (playChar.getCharClass().equals("Fighter")) {
            classIcon = createImageIcon("img/knight.gif", "Very cool knight");
        } else if (playChar.getCharClass().equals("Cleric")) {
            classIcon = createImageIcon("img/cleric.gif", "Very cool cleric");
        } else if (playChar.getCharClass().equals("Wizard")) {
            classIcon = createImageIcon("img/wizard.gif", "Very cool wizard");
        } else if (playChar.getCharClass().equals("Theif")) {
            classIcon = createImageIcon("img/theif.gif", "Very cool theif");
        }
        inventoryicon = createImageIcon("img/inventory.gif", "Backpack");
        mainPanel.add(new JLabel(classIcon), BorderLayout.CENTER);
    }

    // CITATION: from https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html
    // EFFECTS: Returns an image icon from a given path, or null if invalid
    private ImageIcon createImageIcon(String path, String desc) {
        java.net.URL imgURL = getClass().getResource(path);
        if (imgURL != null) {
            return new ImageIcon(imgURL, desc);
        } else {
            System.err.println("Couldn't find file: " + path);
            return null;
        }
    }

    // EFFECTS: Parses and dispatches button inputs
    public void buttonCommand(String command) {
        if (command.equals("Talk to character")) {
            talkToCharacter();
        } else if (command.equals("Give XP")) {
            giveXP();
        } else if (command.equals("Give item")) {
            giveItem();
        } else if (command.equals("Destroy item")) {
            destroyItem();
        } else if (command.equals("View all items")) {
            viewAllItems();
        } else if (command.equals("Trade item")) {
            tradeItem();
        } else if (command.equals("Examine item")) {
            examineItem();
        }
    }

    // EFFECTS: Display all items in character's inventory
    public void viewAllItems() {
        List<Item> listToPrint = playChar.getInventory();
        String title = "Items in " + playChar.getName() + "'s inventory.";
        String body = "<Html>";
        if (listToPrint.isEmpty()) {
            body = body.concat("No items!</Html>");
        } else {
            for (Item item : listToPrint) {
                body = body.concat("\n" + item.getName() + " ");
            }   
        }
        JOptionPane.showMessageDialog(null, body, title, JOptionPane.PLAIN_MESSAGE, inventoryicon);
    }

    // EFFECTS: Display info of selected item
    @Override
    public void examineItem() {
        Item examineItem = selectItem();
        if (examineItem == null) {
            JOptionPane.showMessageDialog(null, "No item with this name", "No item", JOptionPane.ERROR);
            return;
        }
        String title = examineItem.getName();
        String desc = examineItem.getDesc();
        desc = desc.concat("\nValue: $" + examineItem.getValue());
        JOptionPane.showMessageDialog(null, desc, title, JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: Destroy selected item in character's inventory
    public void destroyItem() {
        String removeItem = JOptionPane.showInputDialog("Enter item name");
        if (playChar.removeItem(removeItem)) {
            chatBox.setText(removeItem + " has been destroyed.");
        } else {
            chatBox.setText("No such item");
        }
    }

    // EFFECTS: Selects item in character's invenotry by name, returns null if none
    // of that type exists
    @Override
    public Item selectItem() {
        String selectItem = JOptionPane.showInputDialog("Enter item name");
        for (Item item : playChar.getInventory()) {
            if (item.getName().equals(selectItem)) {
                return item;
            }
        }
        return null;
    }

    // MODIFIES: this
    // EFFECTS: Make new item and give to playChar
    @Override
    public void giveItem() {
        String itemName = JOptionPane.showInputDialog("Enter item name");
        String itemDesc = JOptionPane.showInputDialog("Enter item description");
        String itemValueString = JOptionPane.showInputDialog("Enter item value");
        int itemValueInt = 0;
        try {
            itemValueInt = Integer.parseInt(itemValueString);
        } catch (NumberFormatException e) {
            chatBox.setText("Please enter number for item value");
            return;
        }
        if (itemName == null) {
            itemName = "Air";
            itemDesc = "Thin air";
        } else if (itemDesc == null) {
            itemDesc = "...";
        }
        playChar.addItem(new Item(itemName, itemDesc, itemValueInt));
    }

    // MODIFIES: this
    // EFFECTS: trades item from one character to another
    public void tradeItem() {
        if (characterSelect.getCharacters().size() == 1) {
            chatBox.setText("No other characters to trade to!");
            return;
        }
        Item selectedItem = selectItem();
        if (selectedItem == null) {
            return;
        } else {
            printCharacters();
            String request = "Please enter the name of the character to trade with";
            String transferName = JOptionPane.showInputDialog(null, request, "", JOptionPane.QUESTION_MESSAGE);
            try {
                characterSelect.tradeItem(playChar.getName(), transferName, selectedItem);
            } catch (NoCharWithNameException e) {
                chatBox.setText(playChar.getName() + " can't give an item to themself.");
            } catch (SameCharacterTradeException e) {
                chatBox.setText("There is no character with the name " + transferName + ".");
            }
        }
    }

    // EFFECTS: Displays all characters on screen
    @Override
    public void printCharacters() {
        List<PlayerCharacter> listToPrint = characterSelect.getCharacters();
        String text = "<Html>Avalible characters:";
        for (PlayerCharacter character : listToPrint) {
            if (!character.equals(playChar)) {
                text = text.concat("</br>" + character.getName());
            }
        }
        text = text.concat("</Html>");
        chatBox.setText(text);
    }

    // MODIFIES: this
    // EFFECTS: Increase selected character's XP
    @Override
    public void giveXP() {
        String stringXP = JOptionPane.showInputDialog(null, "Please enter the amount of XP to be added", "XP Window",
                JOptionPane.DEFAULT_OPTION);
        int intXP;
        try {
            intXP = Integer.parseInt(stringXP);
            playChar.addXP(intXP);
            chatBox.setText(intXP + " XP added");
        } catch (NumberFormatException e) {
            chatBox.setText("Could not add XP");
        }
    }

    // EFFECTS: Displays character info in a conversation format
    @Override
    public void talkToCharacter() {
        String name = playChar.getName();
        String charClass = playChar.getCharClass();
        int xp = playChar.getXP();
        String dialogue = "<Html>Hi my name is " + name + "!<br/> I am a "
                + charClass + ". <br/>I have " + xp + " XP.";

        if (playChar.getInventory().isEmpty()) {
            dialogue = dialogue.concat("<br/> I have no items right now, please give me some, then I can talk more.");
        } else {
            dialogue = dialogue.concat("<br/> My net worth is: $" + playChar.getInventoryValue());
            dialogue = dialogue
                    .concat("<br/> My most prized possesion is my " + playChar.getMostValueableItem().getName() + ".");
        }
        dialogue = dialogue.concat("<br/> Bye!");
        JOptionPane.showMessageDialog(null, dialogue, "Hello!", JOptionPane.PLAIN_MESSAGE);
    }

    // EFFECTS: Parse actionEvent to different catagoies and send to respective
    // handlers
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JButton) {
            JButton button = (JButton) e.getSource();
            buttonCommand(button.getText());
        }
    }
}
