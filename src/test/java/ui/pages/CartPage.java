package ui.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CartPage {
    private final ElementsCollection cartItems = $$(".cart_item");
    private final SelenideElement checkoutButton = $("#checkout");
    private final SelenideElement continueShoppingButton = $("#continue-shopping");

    @Step("Проверить количество товаров в корзине: {expected}")
    public CartPage checkItemsCount(int expected) {
        cartItems.shouldHave(CollectionCondition.size(expected));
        return this;
    }

    @Step("Удалить первый товар из корзины")
    public CartPage removeFirstItem() {
        cartItems.first().$("button").click();
        return this;
    }

    @Step("Перейти к оформлению заказа")
    public CheckoutStepOnePage goToCheckout() {
        checkoutButton.click();
        return new CheckoutStepOnePage();
    }

    @Step("Продолжить покупки")
    public InventoryPage continueShopping() {
        continueShoppingButton.click();
        return new InventoryPage();
    }
}
