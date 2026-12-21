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

public class NavigationMenuTest extends BaseTest {
    String backpack;
    String bikeLight;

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
        cartPage = new CartPage();
        menuPage = new MenuPage();
        lazyLoadPage = new LazyLoadPage();
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
        logIn();
    }

    @Test(priority = 65, description = "TC_065")
    public void resetAppStateClearsCart() {
        productsPage.clickProductButton(backpack);
        wait.until(d -> productsPage.productButton(backpack).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(backpack).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickProductButton(bikeLight);
        wait.until(d -> productsPage.productButton(bikeLight).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(bikeLight).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 2);
        Assert.assertEquals(productsPage.cartCount(), 2);
        menuPage.clickMenuButton();
        wait.until(ExpectedConditions.elementToBeClickable(menuPage.resetLink));
        menuPage.clickResetLink();
        wait.until(d -> productsPage.cartCount() == 0);
        Assert.assertEquals(productsPage.cartCount(), 0);
        menuPage.clickCloseButton();
        wait.until(ExpectedConditions.invisibilityOf(menuPage.logoutLink));
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.items.isEmpty());
        Assert.assertTrue(cartPage.items.isEmpty());
    }

    @Test(priority = 67, description = "TC_067")
    public void additionalProductsLoadOnScroll() {
        menuPage.clickMenuButton();
        wait.until(d -> menuPage.visibleMenuItem(menuPage.dynamicCatalogLinks)).click();
        wait.until(d -> menuPage.visibleMenuItem(menuPage.lazyLoadLinks)).click();
        wait.until(ExpectedConditions.textToBePresentInElement(lazyLoadPage.title, "Dynamic Catalog - Lazy Load"));
        Assert.assertEquals(lazyLoadPage.title.getText(), "Dynamic Catalog - Lazy Load");
        wait.until(d -> lazyLoadPage.numberOfProducts() > 0);
        int initialCount = lazyLoadPage.numberOfProducts();
        Assert.assertTrue(initialCount > 0);
        lazyLoadPage.scrollToLastProduct();
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(lazyLoadPage.productCards, initialCount));
        int secondCount = lazyLoadPage.numberOfProducts();
        Assert.assertTrue(secondCount > initialCount);
        lazyLoadPage.scrollToLastProduct();
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(lazyLoadPage.productCards, secondCount));
        Assert.assertTrue(lazyLoadPage.numberOfProducts() > secondCount);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
