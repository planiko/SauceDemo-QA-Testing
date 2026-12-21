package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LogoutAndSessionTest extends BaseTest {


    @BeforeMethod
    public void pageSetUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.ignoring(StaleElementReferenceException.class);
        driver.navigate().to("https://www.saucedemo.com/");

        loginPage = new LoginPage();
        wait.until(ExpectedConditions.visibilityOf(loginPage.usernameField));
        productsPage = new ProductsPage();
        menuPage = new MenuPage();

    }

    @Test(priority = 69, description = "TC_069")
    public void sessionPersistsAfterRefresh() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        driver.navigate().refresh();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test(priority = 70, description = "TC_070")
    public void logout() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        menuPage.clickMenuButton();
        wait.until(ExpectedConditions.elementToBeClickable(menuPage.logoutLink));
        menuPage.clickLogoutLink();
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @Test(priority = 72, description = "TC_072")
    public void accessProtectedPagesWithoutLogin() {
        String[] paths = {
                "/inventory.html",
                "/inventory-item.html",
                "/cart.html",
                "/checkout-step-one.html",
                "/checkout-step-two.html",
                "/checkout-complete.html"
        };
        for (String path : paths) {
            String url = "https://www.saucedemo.com" + path;
            driver.navigate().to(url);
            wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
            Assert.assertTrue(loginPage.loginButton.isDisplayed());
            Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
            wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
            Assert.assertTrue(loginPage.errorMessage.getText().contains(path));
        }
    }

    @Test(priority = 73, description = "TC_073")
    public void returnToProtectedPageAfterLogout() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        menuPage.clickMenuButton();
        wait.until(ExpectedConditions.elementToBeClickable(menuPage.logoutLink));
        menuPage.clickLogoutLink();
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        driver.navigate().back();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
