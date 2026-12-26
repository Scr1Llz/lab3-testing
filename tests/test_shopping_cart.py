import pytest
from src.product import Product
from src.shopping_cart import ShoppingCart


def create_cart():
    products = [
        Product("1", "Телефон", 10000, 5),
        Product("2", "Наушники", 2000, 10)
    ]

    return ShoppingCart(products)


def test_add_product():
    cart = create_cart()

    cart.add_product("1", 2)

    assert cart.items["1"] == 2


def test_add_product_updates_quantity():
    cart = create_cart()

    cart.add_product("1", 2)
    cart.add_product("1", 4)

    assert cart.items["1"] == 4


@pytest.mark.parametrize("quantity", [0, -1])
def test_add_invalid_quantity(quantity):
    cart = create_cart()

    with pytest.raises(ValueError):
        cart.add_product("1", quantity)


def test_add_more_than_stock():
    cart = create_cart()

    with pytest.raises(ValueError):
        cart.add_product("1", 6)


def test_add_unknown_product():
    cart = create_cart()

    with pytest.raises(ValueError):
        cart.add_product("3", 1)


def test_remove_product():
    cart = create_cart()

    cart.add_product("1", 2)
    cart.remove_product("1")

    assert "1" not in cart.items


def test_remove_missing_product():
    cart = create_cart()

    with pytest.raises(ValueError):
        cart.remove_product("1")


def test_calculate_total():
    cart = create_cart()

    cart.add_product("1", 2)
    cart.add_product("2", 3)

    assert cart.calculate_total() == 26000


def test_calculate_total_empty_cart():
    cart = create_cart()

    assert cart.calculate_total() == 0

def test_apply_promo_code():
    cart = create_cart()

    cart.add_product("1", 2)
    cart.add_product("2", 3)
    cart.apply_promo_code("PROMO10")

    assert cart.calculate_total() == 23400


def test_apply_invalid_promo_code():
    cart = create_cart()

    with pytest.raises(ValueError):
        cart.apply_promo_code("INVALID")
