package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.LoginPage;

public class LoginTests extends TestBase {
    @Test
    public void successfulLogin() {
        new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .checkPageIsOpened();
    }

    @Test
    public void wrongPassword() {
        new LoginPage()
                .openPage()
                .loginExpectingError("standard_user", "wrong")
                .checkErrorMessage("Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void wrongUsername() {
        new LoginPage()
                .openPage()
                .loginExpectingError("wrong", "secret_sauce")
                .checkErrorMessage("Epic sadface: Username and password do not match any user in this service");
    }

    @Test
    public void emptyFields() {
        new LoginPage()
                .openPage()
                .clearFields()
                .loginExpectingError("", "")
                .checkErrorMessage("Epic sadface: Username is required");
    }

    @Test
    public void onlyUsername() {
        new LoginPage()
                .openPage()
                .loginExpectingError("standard_user", "")
                .checkErrorMessage("Epic sadface: Password is required");
    }

    @Test
    public void onlyPassword() {
        new LoginPage()
                .openPage()
                .loginExpectingError("", "secret_sauce")
                .checkErrorMessage("Epic sadface: Username is required");
    }
}
