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

public class OrderConfirmationTest extends BaseTest {
    String backpack;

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
        orderConfirmationPage = new OrderConfirmationPage();
        backpack = "Sauce Labs Backpack";
        logIn();
    }

    @Test(priority = 57, description = "TC_057")
    public void completeOrder() {
        productsPage.clickProductButton(backpack);
        wait.until(d -> productsPage.productButton(backpack).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(backpack).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack));
        cartPage.clickCheckoutButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutInformationPage.title, "Checkout: Your Information"));
        Assert.assertEquals(checkoutInformationPage.title.getText(), "Checkout: Your Information");
        fillCheckoutInformation();
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
        checkoutOverviewPage.clickFinishButton();
        wait.until(ExpectedConditions.textToBePresentInElement(orderConfirmationPage.title, "Checkout: Complete!"));
        Assert.assertEquals(orderConfirmationPage.title.getText(), "Checkout: Complete!");
        wait.until(ExpectedConditions.visibilityOf(orderConfirmationPage.confirmationMessage));
        Assert.assertEquals(orderConfirmationPage.confirmationMessage.getText(), "Thank you for your order!");
    }

    @Test(priority = 58, description = "TC_058")
    public void cartIsEmptyAfterOrderCompletion() {
        productsPage.clickProductButton(backpack);
        wait.until(d -> productsPage.productButton(backpack).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(backpack).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack));
        cartPage.clickCheckoutButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutInformationPage.title, "Checkout: Your Information"));
        Assert.assertEquals(checkoutInformationPage.title.getText(), "Checkout: Your Information");
        fillCheckoutInformation();
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
        checkoutOverviewPage.clickFinishButton();
        wait.until(ExpectedConditions.textToBePresentInElement(orderConfirmationPage.title, "Checkout: Complete!"));
        Assert.assertEquals(orderConfirmationPage.title.getText(), "Checkout: Complete!");
        wait.until(ExpectedConditions.visibilityOf(orderConfirmationPage.confirmationMessage));
        Assert.assertEquals(orderConfirmationPage.confirmationMessage.getText(), "Thank you for your order!");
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
