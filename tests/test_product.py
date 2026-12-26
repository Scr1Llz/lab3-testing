from src.product import Product


def test_product_creation():
    product = Product("prod_102", "Смартфон", 59999.99, 10)

    assert product.id == "prod_102"
    assert product.name == "Смартфон"
    assert product.price == 59999.99
    assert product.stock == 10
