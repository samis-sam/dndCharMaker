package persistence;

import java.io.*;

import org.json.JSONObject;

import model.CharacterSelect;

// CITATION: Modeled after JsonSerializationDemo from EdX 
// A writer that converst a CharacterSelect into a JSON representation file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS: Makes a new writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: finds destination file and opens writer, throws
    // FileNotFoundException if destination file can't be opened
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: writes JSON rep of CharacterSelect to desitination file
    public void write(CharacterSelect charSel) {
        JSONObject json = charSel.toJson();
        saveToFile(json.toString(TAB));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    public void saveToFile(String json) {
        writer.print(json);
    }

}
