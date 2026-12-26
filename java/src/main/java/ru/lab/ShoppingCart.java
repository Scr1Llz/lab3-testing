package ru.lab;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart {
    private Map<String, Product> products;
    private Map<String, Integer> items;
    private double discount;

    public ShoppingCart(List<Product> products) {
        this.products = new HashMap<>();
        this.items = new HashMap<>();
        this.discount = 0;

        for (Product product : products) {
            this.products.put(product.getId(), product);
        }
    }

    public void addProduct(String productId, int quantity) {
        if (!products.containsKey(productId)) {
            throw new IllegalArgumentException("Товар не найден");
        }

        if (quantity <= 0) {
            throw new IllegalArgumentException("Количество должно быть положительным");
        }

        Product product = products.get(productId);

        if (quantity > product.getStock()) {
            throw new IllegalArgumentException("Недостаточно товара на складе");
        }

        items.put(productId, quantity);
    }

    public void removeProduct(String productId) {
        if (!items.containsKey(productId)) {
            throw new IllegalArgumentException("Товара нет в корзине");
        }

        items.remove(productId);
    }

    public void applyPromoCode(String promoCode) {
        if ("PROMO10".equals(promoCode)) {
            discount = 10;
        } else {
            throw new IllegalArgumentException("Недействительный промокод");
        }
    }

    public double calculateTotal() {
        double total = 0;

        for (Map.Entry<String, Integer> item : items.entrySet()) {
            Product product = products.get(item.getKey());
            total += product.getPrice() * item.getValue();
        }

        return total * (1 - discount / 100);
    }
}
