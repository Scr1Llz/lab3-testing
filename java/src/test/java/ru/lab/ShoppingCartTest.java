package ru.lab;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {

    private ShoppingCart createCart() {
        List<Product> products = List.of(
                new Product("1", "Телефон", 10000, 5),
                new Product("2", "Наушники", 2000, 10)
        );

        return new ShoppingCart(products);
    }

    @Test
    public void testAddProduct() {
        ShoppingCart cart = createCart();

        assertDoesNotThrow(() -> cart.addProduct("1", 2));
    }

    @Test
    public void testAddProductUpdatesQuantity() {
        ShoppingCart cart = createCart();

        cart.addProduct("1", 2);
        cart.addProduct("1", 4);

        assertEquals(40000, cart.calculateTotal(), 0.001);
    }

    @Test
    public void testAddInvalidQuantity() {
        ShoppingCart cart = createCart();

        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct("1", 0));

        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct("1", -1));
    }

    @Test
    public void testAddMoreThanStock() {
        ShoppingCart cart = createCart();

        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct("1", 6));
    }

    @Test
    public void testAddUnknownProduct() {
        ShoppingCart cart = createCart();

        assertThrows(IllegalArgumentException.class,
                () -> cart.addProduct("3", 1));
    }

    @Test
    public void testRemoveProduct() {
        ShoppingCart cart = createCart();

        cart.addProduct("1", 2);
        cart.removeProduct("1");

        assertEquals(0, cart.calculateTotal(), 0.001);
    }

    @Test
    public void testRemoveMissingProduct() {
        ShoppingCart cart = createCart();

        assertThrows(IllegalArgumentException.class,
                () -> cart.removeProduct("1"));
    }

    @Test
    public void testCalculateTotal() {
        ShoppingCart cart = createCart();

        cart.addProduct("1", 2);
        cart.addProduct("2", 3);

        assertEquals(26000, cart.calculateTotal(), 0.001);
    }

    @Test
    public void testCalculateTotalEmptyCart() {
        ShoppingCart cart = createCart();

        assertEquals(0, cart.calculateTotal(), 0.001);
    }

    @Test
    public void testApplyPromoCode() {
        ShoppingCart cart = createCart();

        cart.addProduct("1", 2);
        cart.addProduct("2", 3);
        cart.applyPromoCode("PROMO10");

        assertEquals(23400, cart.calculateTotal(), 0.001);
    }

    @Test
    public void testApplyInvalidPromoCode() {
        ShoppingCart cart = createCart();

        assertThrows(IllegalArgumentException.class,
                () -> cart.applyPromoCode("INVALID"));
    }
}
