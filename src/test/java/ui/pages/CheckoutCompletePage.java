package ui.pages;

import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;

public class CheckoutCompletePage {
    @Step("Проверить сообщение об успешном заказе")
    public CheckoutCompletePage checkSuccessMessage() {
        $(".complete-header").shouldHave(text("Thank you for your order!"));
        return this;
    }

    @Step("Вернуться на главную страницу")
    public InventoryPage backHome() {
        $("#back-to-products").click();
        return new InventoryPage();
    }
}
