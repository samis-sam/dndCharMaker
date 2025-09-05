package persistence;

import static org.junit.Assert.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.CharacterSelect;
import model.Item;
import model.PlayerCharacter;

import java.util.ArrayList;
import java.util.List;

// CITATION: Modeled after JsonSerializationDemo from EdX
public class JsonWriterTest extends JsonTest{
    
    @Test
    void testWriterInvalidFile() {
        try {
            CharacterSelect charSel = new CharacterSelect();
            JsonWriter writer = new JsonWriter("./data/lalala\0nonohhi.json");
            writer.open();
            fail("IOException Expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterNoCharsInSel() {
        try {
            CharacterSelect charSel = new CharacterSelect();
            JsonWriter writer = new JsonWriter("./data/testWriterNoCharsInSel.json");
            writer.open();
            writer.write(charSel);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterNoCharsInSel.json");
            charSel = reader.read();
            assertEquals(0, charSel.getCharacters().size());
        } catch (IOException e) {
            fail("IO Exception shouldn't have been thrown");
        }
    }

    @Test
    void testWriterNormCharSel() {
        try {
            CharacterSelect charSel = setupNormCharSel();
            JsonWriter writer = new JsonWriter("./data/testWriterNormCharSel.json");
            writer.open();
            writer.write(charSel);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterNormCharSel.json");
            charSel = reader.read();
            
            List<Item> garyInv = setupGaryInv();
            List<Item> markInv = setupMarkInv();
            
            List<PlayerCharacter> characters = charSel.getCharacters();
            assertEquals(2, characters.size());
            checkPlayerCharacter("Gary", "Fighter", 10, garyInv, characters.get(0));
            checkPlayerCharacter("Mark", "Thief", 50, markInv, characters.get(1));

        } catch (IOException e) {
            fail("IO Exception shouldn't have been thrown");
        }
    }

    // Helper to setup Gary's test inventory
    private List<Item> setupGaryInv() {
        List<Item> garyInv = new ArrayList<>();
        garyInv.add(new Item("Sword", "Shiny!", 50));
        return garyInv;
    }

    // Helper to setup Mark's test inventory
    private List<Item> setupMarkInv() {
        List<Item> markInv = new ArrayList<>();
        markInv.add(new Item("Gold", "This is heavy!", 800));
        markInv.add(new Item("Rocks", "This is even heavier", 20));
        return markInv;
    }

    // Helper to setup a standard character select
    private CharacterSelect setupNormCharSel() {
        CharacterSelect charSel = new CharacterSelect();

        PlayerCharacter gary = new PlayerCharacter("Gary", "Fighter");
        PlayerCharacter mark = new PlayerCharacter("Mark", "Thief");

        gary.addItem(new Item("Sword", "Shiny!", 50));
        mark.addItem(new Item("Gold", "This is heavy!", 800));
        mark.addItem(new Item("Rocks", "This is even heavier", 20));

        gary.addXP(10);
        mark.addXP(50);

        charSel.addCharacter(gary);
        charSel.addCharacter(mark);

        return charSel;
    }
}
