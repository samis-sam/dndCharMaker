package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import javax.swing.*;

import model.Event;
import model.EventLog;
import model.PlayerCharacter;

// Main window, acts as the character select GUI.
public class CharacterSelectAppGUI extends CharacterSelectApp implements ActionListener {

    private String[] charClasses = { "Cleric", "Fighter", "Thief", "Wizard" };

    private JFrame frame;
    private JPanel panel;
    private JLabel nameDisplay;
    private JTextField nameField;
    private JPanel subPanel;
    private Boolean subMenuOpen;
    private ImageIcon saveIcon;
    private ImageIcon loadIcon;
    private ImageIcon background;
    private JLabel bgLabel;

    // EFFECTS: Constructor intializes the regular Character select app, the
    // initializes the GUI parts
    public CharacterSelectAppGUI() {
        super(true);
        intialize();
    }

    // MODIFIES: this
    // EFFECTS: Initialises JSwing components
    private void intialize() {
        frame = new JFrame();
        frame.setTitle("D&D Character App");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);
        frame.setLocationRelativeTo(null);
        intializeWindowListener();
        panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.LEADING, 10, 15));
        panel.setBackground(Color.darkGray);
        panel.setPreferredSize(new Dimension(320, 720));
        frame.add(panel, BorderLayout.WEST);
        intializeComponents();
        intializeMenu();
        intializeTextComponents();
        initalizeImageIcons();
        bgLabel = new JLabel(background);
        frame.add(bgLabel);
        subMenuOpen = false;
        frame.setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: Initializes JSwing buttons, text fields, and labels
    private void intializeComponents() {
        JButton recruitButton = new JButton("Recruit character");
        panel.add(recruitButton);
        recruitButton.addActionListener(this);
        JButton exileButton = new JButton("Exile character");
        panel.add(exileButton);
        exileButton.addActionListener(this);
        JButton displayButton = new JButton("Display all characters");
        panel.add(displayButton);
        displayButton.addActionListener(this);
        JButton filterButton = new JButton("Filter characters");
        panel.add(filterButton);
        filterButton.addActionListener(this);
        JButton viewButton = new JButton("View a character");
        panel.add(viewButton);
        viewButton.addActionListener(this);
        JButton closeSubMenuButton = new JButton("Close submenu");
        panel.add(closeSubMenuButton);
        closeSubMenuButton.addActionListener(this);
    }

    // MODIFIES: this
    // EFFECTS: Initializes a windows listener on the jframe for when it closes
    // CITATION: based off alarmsystem print console code
    private void intializeWindowListener() {
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                EventLog printLog = EventLog.getInstance();
                for (Event ev : printLog) {
                    System.out.println(ev.toString() + "\n");
                }
            }
        });
    }

    // EFFECTS: Initalizes text displays and fields
    private void intializeTextComponents() {
        nameField = new JTextField(10);
        nameField.setBackground(Color.lightGray);
        panel.add(nameField);

        nameDisplay = new JLabel("Welcome to the character select");
        nameDisplay.setForeground(Color.WHITE);
        panel.add(nameDisplay);
    }

    // MODIFIES: this
    // EFFECTS: Initialises top bar menu
    private void intializeMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem saveButton = new JMenuItem("Save");
        saveButton.addActionListener(this);
        JMenuItem loadButton = new JMenuItem("Load");
        loadButton.addActionListener(this);
        fileMenu.add(saveButton);
        fileMenu.add(loadButton);
        menuBar.add(fileMenu);
        frame.setJMenuBar(menuBar);
    }

    // EFFECTS: Inializes all image icons
    private void initalizeImageIcons() {
        saveIcon = createImageIcon("img/saved.gif", "app saved");
        loadIcon = createImageIcon("img/loaded.gif", "app loaded");
        background = createImageIcon("img/background.gif", "shiny!");
    }

    // EFFECTS: Determines which button was pressed and dispatches respective
    // command
    private void buttonCommand(String command) {
        if (command.equals("Recruit character")) {
            recruitCharacter();
        } else if (command.equals("Exile character")) {
            removeCharacterGUI();
        } else if (command.equals("Display all characters")) {
            printCharacters(charSelect.getCharacters());
        } else if (command.equals("View a character")) {
            openCharacterMenu();
        } else if (command.equals("Filter characters")) {
            String charClass = pickClass();
            printCharacters(charSelect.getCharByClass(charClass));
        } else if (command.equals("Close submenu")) {
            closeSubPanel();
        }
    }

    // MODIFIES: this
    // EFFECTS: Closes subpanel if open
    private void closeSubPanel() {
        if (subMenuOpen) {
            frame.remove(subPanel);
            frame.add(bgLabel);
            frame.revalidate();
            frame.repaint();
            subMenuOpen = false;
        }
    }

    // MODIFIES: this
    // EFFECTS: Makes new character with name in nameField
    public void recruitCharacter() {
        String name = nameField.getText();
        if (charSelect.getCharByName(name) == null) {
            String charClass = pickClass();
            if (charClass == null) {
                return;
            }
            PlayerCharacter newChar = new PlayerCharacter(name, charClass);
            charSelect.addCharacter(newChar);
            nameDisplay.setText("Welcome " + name + "!");
        } else {
            nameDisplay.setText("This name already exists");
        }
    }

    // EFFECTS: Returns a class chosen from a popup window
    public String pickClass() {
        int charClassNum = JOptionPane.showOptionDialog(null, "Please select a class", "Class Selector",
                JOptionPane.DEFAULT_OPTION, JOptionPane.DEFAULT_OPTION, null, charClasses, 0);

        if (charClassNum == 0) {
            return "Cleric";
        } else if (charClassNum == 1) {
            return "Fighter";
        } else if (charClassNum == 2) {
            return "Theif";
        } else if (charClassNum == 3) {
            return "Wizard";
        } else {
            return null;
        }
    }

    // EFFECTS: Prints all characters in the provided list to display
    public void printCharacters(List<PlayerCharacter> listToPrint) {
        if (listToPrint.isEmpty()) {
            nameDisplay.setText("No characters!");
            return;
        }
        String display = "<Html>Avalible characters: ";
        for (PlayerCharacter character : listToPrint) {
            display = display.concat("<br/>" + character.getName() + ", ");
        }
        display = display.concat("</HTML>");
        nameDisplay.setText(display);
    }

    // MODIFIES: this
    // EFFECTS: Removes character with name in nameField
    public void removeCharacterGUI() {
        String name = nameField.getText();
        if (charSelect.removeCharacter(name)) {
            nameDisplay.setText(name + " has been exiled.");
        } else {
            nameDisplay.setText("No character with name " + name);
        }
    }

    // EFFECTS: Makes a subframe for CharacterAppGUI, removes it before method ends
    public void openCharacterMenu() {
        String name = nameField.getText();
        if (charSelect.getCharByName(name) != null) {
            closeSubPanel();
            PlayerCharacter displayCharacter = charSelect.getCharByName(name);
            subPanel = new JPanel();
            frame.remove(bgLabel);
            frame.add(subPanel, BorderLayout.CENTER);
            new CharacterAppGUI(displayCharacter, charSelect, subPanel);
            panel.revalidate();
            panel.repaint();
            subMenuOpen = true;
        } else {
            nameDisplay.setText("No character with name " + name);
        }
    }

    // EFFECTS: General action listener for the buttons, dispatches commands
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() instanceof JMenuItem) {
            JMenuItem item = (JMenuItem) e.getSource();
            String text = item.getText();
            if (text.equals("Save")) {
                super.saveCharSel();
                JOptionPane.showMessageDialog(null, "File saved successfully", "Saved",
                        JOptionPane.INFORMATION_MESSAGE, saveIcon);
            } else if (text.equals("Load")) {
                super.loadCharSel();
                JOptionPane.showMessageDialog(null, "File loaded successfully", "Loaded",
                        JOptionPane.INFORMATION_MESSAGE, loadIcon);
            }
        } else if (e.getSource() instanceof JButton) {
            JButton button = (JButton) e.getSource();
            buttonCommand(button.getText());
        }
    }

    // CITATION: from
    // https://docs.oracle.com/javase/tutorial/uiswing/components/icon.html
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
}
