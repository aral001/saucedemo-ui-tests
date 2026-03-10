package ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ProductPage {
    private final SelenideElement name = $(".inventory_details_name");
    private final SelenideElement price = $(".inventory_details_price");
    private final SelenideElement addToCartButton = $("button.btn_primary.btn_inventory, button.btn_secondary.btn_inventory");
    private final SelenideElement backButton = $("#back-to-products");

    @Step("Проверить отображение названия товара")
    public ProductPage checkNameVisible() {
        name.shouldBe(visible);
        return this;
    }

    @Step("Проверить отображение цены товара")
    public ProductPage checkPriceVisible() {
        price.shouldBe(visible);
        return this;
    }

    @Step("Добавить товар в корзину")
    public ProductPage addToCart() {
        addToCartButton.click();
        return this;
    }

    @Step("Вернуться к списку товаров")
    public InventoryPage backToInventory() {
        backButton.click();
        return new InventoryPage();
    }
}
