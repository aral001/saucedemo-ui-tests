package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;

public class InventoryTests extends TestBase {
    private InventoryPage login() {
        return new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .checkPageIsOpened();
    }

    @Test
    public void itemsAreVisible() {
        login()
                .checkItemsCountGreaterThan(0);
    }

    @Test
    public void sortByPriceLowToHigh() {
        login()
                .sortBy("lohi");
    }

    @Test
    public void sortByPriceHighToLow() {
        login()
                .sortBy("hilo");
    }

    @Test
    public void sortByNameAZ() {
        login()
                .sortBy("az");
    }

    @Test
    public void sortByNameZA() {
        login()
                .sortBy("za");
    }

    @Test
    public void openProductFromInventory() {
        login()
                .openFirstItem()
                .checkNameVisible()
                .checkPriceVisible();
    }
}
