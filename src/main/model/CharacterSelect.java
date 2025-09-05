package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import model.exception.NoCharWithNameException;
import model.exception.SameCharacterTradeException;
import persistence.Writeable;

import java.util.ArrayList;

// A character select that stores all current characters
public class CharacterSelect implements Writeable {

    List<PlayerCharacter> characters;

    // EFFECTS: Create new character select with no characters stored
    public CharacterSelect() {
        characters = new ArrayList<PlayerCharacter>();
    }

    // MODIFIERS: this
    // EFFECTS: adds character to character select if character isn't already there,
    // and returns true, otherwise false
    public boolean addCharacter(PlayerCharacter c) {
        if (characters.contains(c)) {
            return false;
        } else {
            characters.add(c);
            EventLog.getInstance().logEvent(new Event("Added character: " + c.getName()));
            return true;
        }
    }

    // MODIFIERS: this
    // EFFECTS: removes given character (by name) from character select
    // if character in list and returns true, otherwise false
    public boolean removeCharacter(String name) {
        for (PlayerCharacter character : characters) {
            if (character.getName().equals(name)) {
                characters.remove(character);
                EventLog.getInstance().logEvent(new Event("Removed character: " + character.getName()));
                return true;
            }
        }

        return false;
    }

    // EFFECTS: Return charcter of given name from characters, or null
    public PlayerCharacter getCharByName(String name) {
        for (PlayerCharacter character : characters) {
            if (character.getName().equals(name)) {
                return character;
            }
        }

        return null;
    }

    // EFFECTS: return characters in character select
    // in the order they were added
    public List<PlayerCharacter> getCharacters() {
        return characters;
    }

    // REQUIRES: filter to be one of the class types
    // EFFECTS: return characters in select list filtered by class type
    // in the order they were added
    public List<PlayerCharacter> getCharByClass(String filter) {
        List<PlayerCharacter> filtList = new ArrayList<>();

        for (PlayerCharacter character : characters) {
            if (character.getCharClass().equals(filter)) {
                filtList.add(character);
            }
        }

        return filtList;
    }

    // REQUIRES: Item is in from's inventory and from exists
    // MODIFIES: this
    // EFFECTS: Trades item from one character to another
    public void tradeItem(String from, String to, Item item)
            throws NoCharWithNameException, SameCharacterTradeException {
        if (getCharByName(to) == null) {
            throw new NoCharWithNameException();
        } else if (to.equals(from)) {
            throw new SameCharacterTradeException();
        } else {
            PlayerCharacter toChar = getCharByName(to);
            PlayerCharacter fromChar = getCharByName(from);
            fromChar.removeItem(item.getName());
            toChar.addItem(item);
            Event e = new Event("Traded " + item.getName() + " from " + from + " to " + to + ".");
            EventLog.getInstance().logEvent(e);
        }
    }

    // EFFECTS: returns PlayerCharacters in the select as a JSON array
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("characters", playCharsToJson());
        EventLog.getInstance().logEvent(new Event("File Saved"));
        return json;
    }

    // EFFECTS: Helper for converting each character to json
    private JSONArray playCharsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (PlayerCharacter playChar : characters) {
            jsonArray.put(playChar.toJson());
        }

        EventLog.getInstance().logEvent(new Event("File Loaded"));
        return jsonArray;
    }
}
