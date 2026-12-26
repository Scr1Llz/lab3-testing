package ru.lab;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {

    @Test
    public void testProductCreation() {
        Product product = new Product("prod_102", "Смартфон", 59999.99, 10);

        assertEquals("prod_102", product.getId());
        assertEquals("Смартфон", product.getName());
        assertEquals(59999.99, product.getPrice());
        assertEquals(10, product.getStock());
    }
}
