package persistence;

import org.json.JSONObject;

// CITATION: Modeled after JsonSerializationDemo from EdX 
public interface Writeable {
    // EFFECTS: returns this as JSON object
    JSONObject toJson();
}
