package model;

import org.json.JSONObject;

import persistence.Writeable;

// A basic item that is stored in a character's inventory,
// has a Name, desc, value and type. Can have multiple of the same
public class Item implements Writeable {

    String name;
    String desc;
    int value;

    // EFFECTS: Make new item with respective name, desc and value
    public Item(String name, String desc, int value) {
        this.name = name;
        this.desc = desc;
        this.value = value;
    }

    // EFFECTS: Return item's name
    public String getName() {
        return name;
    }

    // EFFECTS: Return item's description
    public String getDesc() {
        return desc;
    }

    // EFFECTS: Return item's value
    public int getValue() {
        return value;
    }

    // EFFECTS: returns item in JSON obj form
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("desc", desc);
        json.put("value", value);
        return json;
    }
}
