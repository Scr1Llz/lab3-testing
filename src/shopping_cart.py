class ShoppingCart:
    def __init__(self, products):
        self.products = {product.id: product for product in products}
        self.items = {}
        self.discount = 0

    def add_product(self, product_id, quantity):
        if product_id not in self.products:
            raise ValueError("Товар не найден")

        if quantity <= 0:
            raise ValueError("Количество должно быть положительным")

        product = self.products[product_id]

        if quantity > product.stock:
            raise ValueError("Недостаточно товара на складе")

        self.items[product_id] = quantity

    def remove_product(self, product_id):
        if product_id not in self.items:
            raise ValueError("Товара нет в корзине")

        del self.items[product_id]

    def apply_promo_code(self, promo_code):
        if promo_code == "PROMO10":
            self.discount = 10
        else:
            raise ValueError("Недействительный промокод")

    def calculate_total(self):
        total = 0

        for product_id, quantity in self.items.items():
            product = self.products[product_id]
            total += product.price * quantity

        return total * (1 - self.discount / 100)
