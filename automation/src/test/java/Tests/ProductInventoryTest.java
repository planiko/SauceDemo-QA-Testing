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
import org.openqa.selenium.WebElement;
import java.util.List;
import java.util.Arrays;

public class ProductInventoryTest extends BaseTest {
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
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
        logIn();
    }

    @Test(priority = 14, description = "TC_014")
    public void availableProductsAreDisplayed() {
        List<String> expectedProducts = Arrays.asList(
                "Sauce Labs Backpack",
                "Sauce Labs Bike Light",
                "Sauce Labs Onesie",
                "Sauce Labs Bolt T-Shirt",
                "Sauce Labs Fleece Jacket",
                "Test.allTheThings() T-Shirt (Red)"
        );
        Assert.assertEquals(productsPage.products.size(), expectedProducts.size());
        Assert.assertTrue(productsPage.names().containsAll(expectedProducts));
        for (WebElement product : productsPage.products) {
            Assert.assertTrue(product.isDisplayed());
        }
    }

    @Test(priority = 15, description = "TC_015")
    public void openDetailsByProductName() {
        productsPage.clickProductName(backpack);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), backpack);
    }

    @Test(priority = 16, description = "TC_016")
    public void openDetailsByProductImage() {
        productsPage.clickProductImage(bikeLight);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), bikeLight);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
