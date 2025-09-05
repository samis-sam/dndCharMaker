package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CharacterTest {
    
    PlayerCharacter testChar;
    Item tItem;
    Item tItem2;
    Item tItem3;
    Item tItem4;

    @BeforeEach
    void runBefore() {
        testChar = new PlayerCharacter("Test", "Wizard");  
        tItem = new Item("Food", "Yum", 10);
        tItem2 = new Item("Carrot", "Oooh", 50);
        tItem3 = new Item("Gold", "Shiny", 10000);
        tItem4 = new Item("Ruby", "Red", 10000);
    }

    @Test
    void constructorTest() {
        assertTrue(testChar.getName().equals("Test"));
        assertEquals(0, testChar.getXP());
        assertEquals("Wizard", testChar.getCharClass());
        assertTrue(testChar.getInventory().isEmpty());
    }

    @Test
    void addXpTest() {
        assertEquals(0, testChar.getXP());
        testChar.addXP(20);
        assertEquals(20, testChar.getXP());
    }

    void addItemsHelper() {
        testChar.addItem(tItem);
        testChar.addItem(tItem);
        testChar.addItem(tItem2);
    }

    @Test
    void addItemsTest() {
        addItemsHelper();

        List<Item> inventoryCheck = testChar.getInventory();
        assertEquals(3, inventoryCheck.size());
        assertEquals(tItem, inventoryCheck.get(0));
        assertEquals(tItem, inventoryCheck.get(1));
        assertEquals(tItem2, inventoryCheck.get(2));
    }

    @Test
    void removeItemsTest() {
        addItemsHelper();
        
        assertTrue(testChar.removeItem("Food"));
        assertFalse(testChar.removeItem("Giant mountain"));

        List<Item> inventoryCheck = testChar.getInventory();
        assertEquals(2, inventoryCheck.size());
        assertEquals(tItem, inventoryCheck.get(0));
        assertEquals(tItem2, inventoryCheck.get(1));
    }

    @Test
    void getMostValueableItemsAndNoItemsTest() {
        assertNull(testChar.getMostValueableItem()); // Nothing in inventory here

        addItemsHelper();
        testChar.addItem(tItem3);
        testChar.addItem(tItem4);

        assertEquals(tItem3, testChar.getMostValueableItem());
    }

    @Test
    void getInventoryValueTest() {
        assertEquals(0, testChar.getInventoryValue());

        addItemsHelper();
        testChar.addItem(tItem3);
        testChar.addItem(tItem4);

        assertEquals(20070, testChar.getInventoryValue());
    }
}