package persistence;

import java.util.List;

import model.Item;
import model.PlayerCharacter;

import static org.junit.jupiter.api.Assertions.assertEquals;

// CITATION: Modeled after JsonSerializationDemo from EdX 
public class JsonTest {
    
    // Shorthand test for ensuring the read character and the original character are the same
    protected void checkPlayerCharacter(String name, String chClass, int xp, List<Item> inv, PlayerCharacter playChr) {
        assertEquals(name, playChr.getName());
        assertEquals(chClass, playChr.getCharClass());
        assertEquals(xp, playChr.getXP());

        List<Item> checkInv = playChr.getInventory();

        for (Item refItem : inv) {
            int indexNum = inv.indexOf(refItem);
            checkItem(refItem, checkInv.get(indexNum));
        }
    }

    // Helper test for ensuring the read item and the original item are the same
    protected void checkItem(Item refItem, Item checkItem) {
        assertEquals(refItem.getName(), checkItem.getName());
        assertEquals(refItem.getDesc(), checkItem.getDesc());
        assertEquals(refItem.getValue(), checkItem.getValue());
    }
}
