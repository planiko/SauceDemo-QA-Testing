package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.Arrays;

public class ProductDetailsTest extends BaseTest {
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
        productDetailsPage = new ProductDetailsPage();
        cartPage = new CartPage();
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
        logIn();
    }

    @Test(priority = 22, description = "TC_022")
    public void productNameAndPriceMatch() {
        String productName = productsPage.productNameText(backpack);
        String productPrice = productsPage.productPrice(backpack);
        productsPage.clickProductName(backpack);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), productName);
        Assert.assertEquals(productDetailsPage.productPrice.getText(), productPrice);
    }

    @Test(priority = 23, description = "TC_023")
    public void returnToProducts() {
        productsPage.clickProductName(bikeLight);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), bikeLight);
        productDetailsPage.clickBackButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
    }

    @Test(priority = 24, description = "TC_024")
    public void addProductFromDetails() {
        productsPage.clickProductName(backpack);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), backpack);
        productDetailsPage.clickCartButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productDetailsPage.cartButton, "Remove"));
        Assert.assertEquals(productDetailsPage.cartButton.getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack));
        Assert.assertEquals(cartPage.quantity(backpack), "1");
    }

    @Test(priority = 25, description = "TC_025")
    public void removeProductFromDetails() {
        productsPage.clickProductName(backpack);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), backpack);
        productDetailsPage.clickCartButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productDetailsPage.cartButton, "Remove"));
        Assert.assertEquals(productDetailsPage.cartButton.getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productDetailsPage.clickCartButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productDetailsPage.cartButton, "Add to cart"));
        Assert.assertEquals(productDetailsPage.cartButton.getText(), "Add to cart");
        wait.until(d -> productsPage.cartCount() == 0);
        Assert.assertEquals(productsPage.cartCount(), 0);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.items.isEmpty());
        Assert.assertTrue(cartPage.items.isEmpty());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
