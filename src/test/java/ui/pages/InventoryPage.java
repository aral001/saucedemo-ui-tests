package ui.pages;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class InventoryPage {
    private final SelenideElement title = $(".title");
    private final ElementsCollection items = $$(".inventory_item");
    private final SelenideElement sortSelect = $(".product_sort_container");
    private final SelenideElement cartIcon = $(".shopping_cart_link");

    @Step("Проверить, что страница товаров открыта")
    public InventoryPage checkPageIsOpened() {
        title.shouldBe(visible).shouldHave(text("Products"));
        return this;
    }

    @Step("Проверить, что количество товаров > {count}")
    public InventoryPage checkItemsCountGreaterThan(int count) {
        items.shouldHave(CollectionCondition.sizeGreaterThan(count));
        return this;
    }

    @Step("Сортировать товары по значению: {value}")
    public InventoryPage sortBy(String value) {
        sortSelect.selectOptionByValue(value);
        return this;
    }

    @Step("Открыть первый товар")
    public ProductPage openFirstItem() {
        items.first().$(".inventory_item_name").click();
        return new ProductPage();
    }

    @Step("Открыть корзину")
    public CartPage openCart() {
        cartIcon.click();
        return new CartPage();
    }
}
