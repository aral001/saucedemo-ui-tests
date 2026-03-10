package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.LoginPage;
import ui.pages.ProductPage;

public class ProductTests extends TestBase {
    private ProductPage openFirstProduct() {
        return new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .openFirstItem();
    }

    @Test
    public void productNameAndPriceVisible() {
        openFirstProduct()
                .checkNameVisible()
                .checkPriceVisible();
    }

    @Test
    public void addToCartFromProductPage() {
        openFirstProduct()
                .addToCart()
                .backToInventory()
                .openCart()
                .checkItemsCount(1);
    }

    @Test
    public void backToInventoryFromProductPage() {
        openFirstProduct()
                .backToInventory()
                .checkPageIsOpened();
    }
}
