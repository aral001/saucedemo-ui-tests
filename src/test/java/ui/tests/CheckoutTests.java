package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.CheckoutStepOnePage;
import ui.pages.LoginPage;

public class CheckoutTests extends TestBase {
    private CheckoutStepOnePage prepareCheckout() {
        return new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .openFirstItem()
                .addToCart()
                .backToInventory()
                .openCart()
                .goToCheckout()
                .checkPageIsOpened();
    }

    @Test
    public void successfulCheckout() {
        prepareCheckout()
                .fillForm("Aral", "Test", "123456")
                .continueCheckout()
                .checkPageIsOpened()
                .checkTotalVisible()
                .finish()
                .checkSuccessMessage();
    }

    @Test
    public void emptyFormShowsError() {
        prepareCheckout()
                .continueExpectingError()
                .checkError("Error: First Name is required");
    }

    @Test
    public void onlyFirstName() {
        prepareCheckout()
                .fillForm("Aral", "", "")
                .continueExpectingError()
                .checkError("Error: Last Name is required");
    }

    @Test
    public void onlyLastName() {
        prepareCheckout()
                .fillForm("", "Test", "")
                .continueExpectingError()
                .checkError("Error: First Name is required");
    }

    @Test
    public void onlyPostalCode() {
        prepareCheckout()
                .fillForm("", "", "123456")
                .continueExpectingError()
                .checkError("Error: First Name is required");
    }
}
