package ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class CheckoutStepOnePage {
    private final SelenideElement firstName = $("#first-name");
    private final SelenideElement lastName = $("#last-name");
    private final SelenideElement postalCode = $("#postal-code");
    private final SelenideElement continueButton = $("#continue");
    private final SelenideElement errorMessage = $(".error-message-container");

    @Step("Проверить, что открыта форма ввода данных")
    public CheckoutStepOnePage checkPageIsOpened() {
        $("span.title").shouldHave(text("Checkout: Your Information"));
        return this;
    }

    @Step("Заполнить форму: {f} {l} {p}")
    public CheckoutStepOnePage fillForm(String f, String l, String p) {
        firstName.setValue(f);
        lastName.setValue(l);
        postalCode.setValue(p);
        return this;
    }

    @Step("Продолжить оформление")
    public CheckoutStepTwoPage continueCheckout() {
        continueButton.click();
        return new CheckoutStepTwoPage();
    }

    @Step("Продолжить оформление (ожидаем ошибку)")
    public CheckoutStepOnePage continueExpectingError() {
        continueButton.click();
        return this;
    }

    @Step("Проверить ошибку: {text}")
    public CheckoutStepOnePage checkError(String text) {
        errorMessage.shouldBe(visible).shouldHave(text(text));
        return this;
    }
}
