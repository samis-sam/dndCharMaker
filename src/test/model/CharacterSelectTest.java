package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exception.NoCharWithNameException;
import model.exception.SameCharacterTradeException;

public class CharacterSelectTest {

    PlayerCharacter testChar;
    PlayerCharacter testChar2;
    PlayerCharacter testChar3;
    CharacterSelect testSel;
    Item testItem;

    @BeforeEach
    void runBefore() {
        testChar = new PlayerCharacter("test", "Wizard");
        testChar2 = new PlayerCharacter("test2", "Warrior");
        testChar3 = new PlayerCharacter("test3", "Warrior");
        testSel = new CharacterSelect();
        testItem = new Item("Rock", "My testing rock", 100);
    }

    @Test
    void testConstructor() {
        assertTrue(testSel.getCharacters().isEmpty());
    }

    @Test
    void testAddCharacter() {
        assertTrue(testSel.addCharacter(testChar));

        assertEquals(1, testSel.getCharacters().size());
        assertEquals(testChar, testSel.getCharacters().get(0));
    }

    @Test
    void testAddMultipleCharacters() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));

        List<PlayerCharacter> checkList = testSel.getCharacters();

        assertEquals(2, checkList.size());
        assertEquals(testChar, checkList.get(0));
        assertEquals(testChar2, checkList.get(1));
    }

    @Test
    void testAddSameCharacterTwice() {
        assertTrue(testSel.addCharacter(testChar));
        assertFalse(testSel.addCharacter(testChar));

        assertEquals(1, testSel.getCharacters().size());
        assertEquals(testChar, testSel.getCharacters().get(0));
    }

    @Test
    void testFilter() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        assertTrue(testSel.addCharacter(testChar3));

        List<PlayerCharacter> checkList = testSel.getCharByClass("Warrior");

        assertEquals(2, checkList.size());
        assertEquals(testChar2, checkList.get(0));
        assertEquals(testChar3, checkList.get(1));
    }

    @Test
    void testFilterNoResults() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        assertTrue(testSel.addCharacter(testChar3));

        List<PlayerCharacter> checkList = testSel.getCharByClass("Paladin");

        assertTrue(checkList.isEmpty());
    }

    @Test
    void testRemoveCharacterInList() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));

        assertTrue(testSel.removeCharacter("test"));
        assertEquals(1, testSel.getCharacters().size());
        assertEquals(testChar2, testSel.getCharacters().get(0));
    }

    @Test
    void testRemoveCharacterInListOnlyOne() {
        assertTrue(testSel.addCharacter(testChar2));

        assertTrue(testSel.removeCharacter("test2"));
        assertTrue(testSel.getCharacters().isEmpty());
    }

    @Test
    void testRemoveCharacterNotInList() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));

        assertFalse(testSel.removeCharacter("test3"));

        assertEquals(2, testSel.getCharacters().size());
        assertEquals(testChar, testSel.getCharacters().get(0));
        assertEquals(testChar2, testSel.getCharacters().get(1));
    }

    @Test
    void testIsNameInList() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));

        assertEquals(testChar, testSel.getCharByName("test"));
        assertEquals(testChar2, testSel.getCharByName("test2"));
        assertNull(testSel.getCharByName("ahhhhhhhh"));
    }

    @Test
    void testTradeNoChar() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        testChar.addItem(testItem);
        try {
            testSel.tradeItem("test", "notExistant", testItem);
            fail("Should've thrown NoCharWithNameException");
        } catch (NoCharWithNameException e) {
            // Pass
        } catch (SameCharacterTradeException e) {
            fail("Should not have thrown SameCharacterTradeException");
        }
        assertTrue(testChar.getInventory().contains(testItem));
    }

    @Test
    void testTradeSameChar() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        testChar.addItem(testItem);
        try {
            testSel.tradeItem("test", "test", testItem);
            fail("Should've thrown SameCharacterTradeException");
        } catch (NoCharWithNameException e) {
            fail("Should not have thrown NoCharWithNameException");
        } catch (SameCharacterTradeException e) {
            // Pass
        }
        assertTrue(testChar.getInventory().contains(testItem));
    }

    @Test
    void testTradeReg() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        testChar.addItem(testItem);
        try {
            testSel.tradeItem("test", "test2", testItem);
            // Pass
        } catch (NoCharWithNameException e) {
            fail("Should not have thrown NoCharWithNameException");
        } catch (SameCharacterTradeException e) {
            fail("Should not have thrown SameCharacterTradeException");
        }
        assertFalse(testChar.getInventory().contains(testItem));
        assertTrue(testChar2.getInventory().contains(testItem));
    }

    @Test
    void testTradeTwoItem() {
        assertTrue(testSel.addCharacter(testChar));
        assertTrue(testSel.addCharacter(testChar2));
        testChar.addItem(testItem);
        testChar.addItem(testItem);
        try {
            testSel.tradeItem("test", "test2", testItem);
            // Pass
        } catch (NoCharWithNameException e) {
            fail("Should not have thrown NoCharWithNameException");
        } catch (SameCharacterTradeException e) {
            fail("Should not have thrown SameCharacterTradeException");
        }
        assertTrue(testChar.getInventory().contains(testItem));
        assertTrue(testChar2.getInventory().contains(testItem));
        assertEquals(1, testChar.getInventory().size());
        assertEquals(1, testChar2.getInventory().size());
    }
}
