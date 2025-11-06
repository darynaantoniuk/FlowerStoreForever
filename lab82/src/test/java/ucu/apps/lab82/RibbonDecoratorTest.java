package ucu.apps.lab82;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import ucu.apps.lab82.decorators.RibbonDecorator;

public class RibbonDecoratorTest {

    @Test
    public void testRibbonDecorator() {
        Item item = new Item();
        item.setPrice(10);
        item.setName("Flower Bouquet");

        RibbonDecorator decoratedItem = new RibbonDecorator(item);
        assertEquals(50, decoratedItem.getPrice(),
         "The decorated price should be 23");

        assertEquals("Ribbon: 40 dollars", 
        decoratedItem.getDescription(), 
        "The description should match the decorator's description");
    }
}