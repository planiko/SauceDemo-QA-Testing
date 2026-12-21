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
import java.util.List;
import java.util.Collections;

public class ProductSortingTest extends BaseTest {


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

        logIn();
    }

    @Test(priority = 18, description = "TC_018")
    public void sortProductsByNameAscending() {
        List<String> expectedOrder = productsPage.names();
        Collections.sort(expectedOrder);
        Assert.assertEquals(expectedOrder.size(), 6);
        productsPage.selectSortOption("Name (A to Z)");
        wait.until(d -> productsPage.names().equals(expectedOrder));
        Assert.assertEquals(productsPage.names(), expectedOrder);
    }

    @Test(priority = 19, description = "TC_019")
    public void sortProductsByNameDescending() {
        List<String> expectedOrder = productsPage.names();
        Collections.sort(expectedOrder, Collections.reverseOrder());
        Assert.assertEquals(expectedOrder.size(), 6);
        productsPage.selectSortOption("Name (Z to A)");
        wait.until(d -> productsPage.names().equals(expectedOrder));
        Assert.assertEquals(productsPage.names(), expectedOrder);
    }

    @Test(priority = 20, description = "TC_020")
    public void sortProductsByPriceAscending() {
        List<Double> expectedOrder = productsPage.prices();
        Collections.sort(expectedOrder);
        Assert.assertEquals(expectedOrder.size(), 6);
        productsPage.selectSortOption("Price (low to high)");
        wait.until(d -> productsPage.prices().equals(expectedOrder));
        Assert.assertEquals(productsPage.prices(), expectedOrder);
    }

    @Test(priority = 21, description = "TC_021")
    public void sortProductsByPriceDescending() {
        List<Double> expectedOrder = productsPage.prices();
        Collections.sort(expectedOrder, Collections.reverseOrder());
        Assert.assertEquals(expectedOrder.size(), 6);
        productsPage.selectSortOption("Price (high to low)");
        wait.until(d -> productsPage.prices().equals(expectedOrder));
        Assert.assertEquals(productsPage.prices(), expectedOrder);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
