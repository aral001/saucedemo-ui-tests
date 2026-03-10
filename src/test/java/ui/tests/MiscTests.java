package ui.tests;

import org.junit.jupiter.api.Test;
import ui.base.TestBase;
import ui.pages.LoginPage;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.title;

public class MiscTests extends TestBase {
    @Test
    public void logoutFromMenu() {
        new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .checkPageIsOpened();

        $("#react-burger-menu-btn").click();
        $("#logout_sidebar_link").click();

        $("#login-button").shouldBe(visible);
    }

    @Test
    public void directInventoryWithoutLogin() {
        open("/inventory.html");
        $("#login-button").shouldBe(visible);
    }

    @Test
    public void pageLoadTimeUnder3Seconds() {
        long start = System.currentTimeMillis();
        new LoginPage().openPage();
        long loadTime = System.currentTimeMillis() - start;

        assert loadTime < 3000;
    }

    @Test
    public void checkTitleTag() {
        new LoginPage().openPage();
        String title = title();
        assert title.contains("Swag Labs");
    }

    @Test
    public void backButtonFromProductPage() {
        new LoginPage()
                .openPage()
                .login("standard_user", "secret_sauce")
                .openFirstItem()
                .backToInventory()
                .checkPageIsOpened();
    }
}
