package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;

public class CartTests extends TestBase {
    private InventoryPage login() {
        return new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .checkPageIsOpened();
    }

    @Test
    public void addItemToCart() {
        login()
                .openFirstItem()
                .addToCart()
                .backToInventory()
                .openCart()
                .checkItemsCount(1);
    }

    @Test
    public void removeItemFromCart() {
        login()
                .openFirstItem()
                .addToCart()
                .backToInventory()
                .openCart()
                .checkItemsCount(1)
                .removeFirstItem()
                .checkItemsCount(0);
    }

    @Test
    public void goToCheckoutFromCart() {
        login()
                .openFirstItem()
                .addToCart()
                .backToInventory()
                .openCart()
                .goToCheckout()
                .checkPageIsOpened();
    }
}
