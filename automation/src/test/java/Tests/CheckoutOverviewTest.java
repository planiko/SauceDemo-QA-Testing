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
import java.util.Arrays;

public class CheckoutOverviewTest extends BaseTest {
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
        checkoutInformationPage = new CheckoutInformationPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
        logIn();
    }

    @Test(priority = 53, description = "TC_053")
    public void itemTotalEqualsSumOfProductPrices() {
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
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack, bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack, bikeLight));
        cartPage.clickCheckoutButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutInformationPage.title, "Checkout: Your Information"));
        Assert.assertEquals(checkoutInformationPage.title.getText(), "Checkout: Your Information");
        fillCheckoutInformation();
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
        wait.until(d -> checkoutOverviewPage.productPrices.size() == 2);
        Assert.assertEquals(checkoutOverviewPage.productPrices.size(), 2);
        double sum = 0;
        for (WebElement price : checkoutOverviewPage.productPrices) {
            sum += Double.parseDouble(price.getText().replace("$", ""));
        }
        Assert.assertEquals(checkoutOverviewPage.itemTotalAmount(), sum, 0.001);
    }

    @Test(priority = 54, description = "TC_054")
    public void taxEqualsEightPercentOfItemTotal() {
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
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack, bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack, bikeLight));
        cartPage.clickCheckoutButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutInformationPage.title, "Checkout: Your Information"));
        Assert.assertEquals(checkoutInformationPage.title.getText(), "Checkout: Your Information");
        fillCheckoutInformation();
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
        double expectedTax = Math.round(checkoutOverviewPage.itemTotalAmount() * 0.08 * 100) / 100.0;
        Assert.assertEquals(checkoutOverviewPage.taxAmount(), expectedTax, 0.001);
    }

    @Test(priority = 55, description = "TC_055")
    public void orderTotalEqualsItemTotalPlusTax() {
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
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack, bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack, bikeLight));
        cartPage.clickCheckoutButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutInformationPage.title, "Checkout: Your Information"));
        Assert.assertEquals(checkoutInformationPage.title.getText(), "Checkout: Your Information");
        fillCheckoutInformation();
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
        double expectedTotal = checkoutOverviewPage.itemTotalAmount() + checkoutOverviewPage.taxAmount();
        Assert.assertEquals(checkoutOverviewPage.totalAmount(), expectedTotal, 0.001);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
