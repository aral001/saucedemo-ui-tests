package ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CheckoutStepTwoPage {
    private final SelenideElement finishButton = $("#finish");
    private final SelenideElement totalLabel = $(".summary_total_label");

    @Step("Проверить, что открыта страница Overview")
    public CheckoutStepTwoPage checkPageIsOpened() {
        $("span.title").shouldHave(text("Checkout: Overview"));
        return this;
    }

    @Step("Проверить отображение итоговой суммы")
    public CheckoutStepTwoPage checkTotalVisible() {
        totalLabel.shouldBe(visible);
        return this;
    }

    @Step("Завершить оформление заказа")
    public CheckoutCompletePage finish() {
        finishButton.click();
        return new CheckoutCompletePage();
    }
}
