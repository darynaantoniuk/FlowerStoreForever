package ucu.apps.lab82;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import ucu.apps.lab82.decorators.BasketDecorator;

public class BasketDecoratorTest {

    @Test
    public void testBasketDecorator() {
        Item item = new Item();
        item.setPrice(10);
        item.setName("Fruit Basket");

        BasketDecorator decoratedItem = new BasketDecorator(item);

        assertEquals(23, decoratedItem.getPrice(), "The decorated price should be 23");

        assertEquals("Basket: 13 dollars", decoratedItem.getDescription(), "The description should match the decorator's description");
    }
}

