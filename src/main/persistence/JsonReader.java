package persistence;

import java.util.ArrayList;
import java.util.List;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.CharacterSelect;
import model.Item;
import model.PlayerCharacter;

// CITATION: Modeled after JsonSerializationDemo from EdX 
// Represents a reader that reads Character Select data from JSON data in a saved file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads characterSelect from file and returns it
    public CharacterSelect read() throws IOException {
        String jsondata = readFile(source);
        JSONObject jsonObject = new JSONObject(jsondata);
        return parseCharSelec(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    public String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses character select from a given object and returns it
    private CharacterSelect parseCharSelec(JSONObject jsonObject) {
        CharacterSelect charSel = new CharacterSelect();
        addPlayChars(charSel, jsonObject);
        return charSel;
    }

    // MODIFIES: CharacterSelect
    // EFFECTS: parses PlayerCharacters from given obj and adds them to character
    // select
    private void addPlayChars(CharacterSelect charSel, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("characters");
        for (Object json : jsonArray) {
            JSONObject nextChar = (JSONObject) json;
            addPlayChar(charSel, nextChar);
        }
    }

    // MODIFIES: CharacterSelect
    // EFFECTS: parses a PlayerCharacter from given obj and adds them to character
    // select
    private void addPlayChar(CharacterSelect charSel, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String charClass = jsonObject.getString("charClass");
        int xp = jsonObject.getInt("xp");

        PlayerCharacter character = new PlayerCharacter(name, charClass);
        character.addXP(xp);

        List<Item> inv = addItems(jsonObject);
        for (Item item : inv) {
            character.addItem(item);
        }

        charSel.addCharacter(character);
    }

    // MODIFIES: PlayerCharacter
    // EFFECTS: parses items from given PlayerCharacter and adds them to said
    // character
    private List<Item> addItems(JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("inventory");
        List<Item> inventory = new ArrayList<>();
        for (Object json : jsonArray) {
            JSONObject nextItem = (JSONObject) json;
            addItem(inventory, nextItem);
        }
        return inventory;
    }

    // MODIFIES: PlayerCharacter
    // EFFECTS: parses an Item from given PlayerCharacter and adds it to said
    // character
    private void addItem(List<Item> inv, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        String desc = jsonObject.getString("desc");
        int value = jsonObject.getInt("value");
        inv.add(new Item(name, desc, value));
    }
}
