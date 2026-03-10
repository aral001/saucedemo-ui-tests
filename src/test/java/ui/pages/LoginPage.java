package ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage {

    private final SelenideElement username = $("#user-name");
    private final SelenideElement password = $("#password");
    private final SelenideElement loginButton = $("#login-button");
    private final SelenideElement errorMessage = $(".error-message-container");

    @Step("Открыть страницу логина")
    public LoginPage openPage() {
        open("/");
        return this;
    }
    @Step("Войти в систему: {user} / {pass}")
    public InventoryPage login(String user, String pass) {
        username.setValue(user);
        password.setValue(pass);
        loginButton.click();
        return new InventoryPage();
    }

    @Step("Войти с ошибкой: {user} / {pass}")
    public LoginPage loginExpectingError(String user, String pass) {
        username.setValue(user);
        password.setValue(pass);
        loginButton.click();
        return this;
    }

    @Step("Очистить поля логина")
    public LoginPage clearFields() {
        username.clear();
        password.clear();
        return this;
    }

    @Step("Проверить сообщение об ошибке: {text}")
    public LoginPage checkErrorMessage(String text) {
        errorMessage.shouldBe(visible).shouldHave(text(text));
        return this;
    }
}
