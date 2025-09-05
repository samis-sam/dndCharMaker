package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ItemTest {

    Item testItem;

    @BeforeEach
    void runBefore() {
        testItem = new Item("Crown", "super", 1000);
    }

    @Test
    void constructorTest() {
        assertEquals("Crown", testItem.getName());
        assertEquals("super", testItem.getDesc());
        assertEquals(1000, testItem.getValue());
    }
}
