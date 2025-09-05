package persistence;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.CharacterSelect;
import model.Item;
import model.PlayerCharacter;

import java.util.ArrayList;
import java.util.List;

// CITATION: Modeled after JsonSerializationDemo from EdX
public class JsonReaderTest extends JsonTest{
 
    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/doesntExist.json");
        try {
            CharacterSelect charSel = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // Pass
        }

    }

    @Test
    void testReaderNoCharsInSelect() {
        JsonReader reader = new JsonReader("./data/testReaderEmptySelect.json");
        try {
            CharacterSelect charSel = reader.read();
            assertEquals(0, charSel.getCharacters().size());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderNormCharSel() {
        JsonReader reader = new JsonReader("./data/testReaderNormSel.json");

        List<Item> oceanInv = setupOceanInv();
        List<Item> billInv = setupBillInv();

        try {
            CharacterSelect charSel = reader.read();
            assertEquals(2, charSel.getCharacters().size());

            List<PlayerCharacter> characters = charSel.getCharacters();

            checkPlayerCharacter("Frank Ocean", "Wizard", 200, oceanInv, characters.get(0));
            checkPlayerCharacter("Bill", "Fighter", 50, billInv, characters.get(1));

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    // Helper to setup Frank's test inventory
    private List<Item> setupOceanInv() {
        List<Item> oceanInv = new ArrayList<>();
        oceanInv.add(new Item("New Music", "Yess!", 999));
        return oceanInv;
    }

    // Helper to setup Bill's test inventory
    private List<Item> setupBillInv() {
        List<Item> billInv = new ArrayList<>();
        billInv.add(new Item("Car", "An entire car?", 10000));
        billInv.add(new Item("Car", "Another car!?", 1));
        billInv.add(new Item("Car Keys", "Fair enough", 10));
        return billInv;
    }
}
