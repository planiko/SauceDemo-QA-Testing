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
import java.util.Arrays;

public class EndToEndTest extends BaseTest {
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
        orderConfirmationPage = new OrderConfirmationPage();
        menuPage = new MenuPage();
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
    }

    @Test(priority = 96, description = "TC_096")
    public void purchaseOneProductAndLogOut() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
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
        orderConfirmationPage.clickBackHomeButton();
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

    @Test(priority = 97, description = "TC_097")
    public void purchaseMultipleProducts() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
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
        checkoutOverviewPage.clickFinishButton();
        wait.until(ExpectedConditions.textToBePresentInElement(orderConfirmationPage.title, "Checkout: Complete!"));
        Assert.assertEquals(orderConfirmationPage.title.getText(), "Checkout: Complete!");
        wait.until(ExpectedConditions.visibilityOf(orderConfirmationPage.confirmationMessage));
        Assert.assertEquals(orderConfirmationPage.confirmationMessage.getText(), "Thank you for your order!");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
