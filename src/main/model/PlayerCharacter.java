package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// Represents a character with a given name, xp and inventory
public class PlayerCharacter implements Writeable {

    private String name;
    private String charClass;
    private int xp;
    private List<Item> inventory;

    // EFFECTS: Make new character with given name, class, no xp and empty inventory
    public PlayerCharacter(String name, String charClass) {
        this.name = name;
        this.charClass = charClass;
        xp = 0;
        inventory = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: Add given item to inventory
    public void addItem(Item item) {
        inventory.add(item);
        EventLog.getInstance().logEvent(new Event("Gave " + getName() + " item: " + item.getName() + "."));
    }

    // MODIFIES: this
    // EFFECTS: Remove first item with given name from inventory and return true,
    // return false if item isn't in inventory
    public Boolean removeItem(String name) {
        for (Item item : inventory) {
            if (item.getName().equals(name)) {
                inventory.remove(item);
                EventLog.getInstance().logEvent(new Event("Item: " + name + " removed from " + getName() + "."));
                return true;
            }
        }

        return false;
    }

    // EFFECTS: Return most valuable item in inventory (first added if tie),
    // or null if there's none
    public Item getMostValueableItem() {
        int highestValue = 0;
        Item valueableItem = null;
        for (Item item : inventory) {
            if (item.getValue() > highestValue) {
                valueableItem = item;
                highestValue = item.getValue();
            }
        }
        return valueableItem;
    }

    // EFFECTS: Return total inventory value
    public int getInventoryValue() {
        int totalValue = 0;
        for (Item item : inventory) {
            totalValue = totalValue + item.getValue();
        }
        return totalValue;
    }

    // EFFECTS: return inventory
    public List<Item> getInventory() {
        return inventory;
    }

    // EFFECTS: increase xp by given amount
    public void addXP(int newXp) {
        xp = xp + newXp;
        EventLog.getInstance().logEvent(new Event(newXp + " XP added to " + getName() + "."));
    }

    // EFFECTS: return name
    public String getName() {
        return name;
    }

    // EFFECTS: return xp
    public int getXP() {
        return xp;
    }

    // EFFECTS: return class
    public String getCharClass() {
        return charClass;
    }

    // EFFECTS: returns a Character is JSON form and its items in a JSON array
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("charClass", charClass);
        json.put("xp", xp);
        json.put("inventory", invToJson());

        return json;
    }

    // EFFECTS: Helper for converting each inventory item to json
    private JSONArray invToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Item item : inventory) {
            jsonArray.put(item.toJson());
        }

        return jsonArray;
    }
}
