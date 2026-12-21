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

public class ShoppingCartTest extends BaseTest {
    String backpack;
    String bikeLight;
    String onesie;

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
        backpack = "Sauce Labs Backpack";
        bikeLight = "Sauce Labs Bike Light";
        onesie = "Sauce Labs Onesie";
        logIn();
    }

    @Test(priority = 27, description = "TC_027")
    public void emptyCartDisplaysNoProducts() {
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.items.isEmpty());
        Assert.assertTrue(cartPage.items.isEmpty());
    }

    @Test(priority = 28, description = "TC_028")
    public void addOneProduct() {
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
    }

    @Test(priority = 29, description = "TC_029")
    public void addMultipleProducts() {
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
        productsPage.clickProductButton(onesie);
        wait.until(d -> productsPage.productButton(onesie).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(onesie).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 3);
        Assert.assertEquals(productsPage.cartCount(), 3);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack, bikeLight, onesie)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack, bikeLight, onesie));
    }

    @Test(priority = 31, description = "TC_031")
    public void removeProductFromProductsPage() {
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
        productsPage.clickProductButton(backpack);
        wait.until(d -> productsPage.productButton(backpack).getText().equals("Add to cart"));
        Assert.assertEquals(productsPage.productButton(backpack).getText(), "Add to cart");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> cartPage.names().equals(Arrays.asList(bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(bikeLight));
        Assert.assertEquals(cartPage.quantity(bikeLight), "1");
    }

    @Test(priority = 32, description = "TC_032")
    public void removeProductFromCartPage() {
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
        cartPage.clickRemoveButton(backpack);
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        wait.until(d -> cartPage.names().equals(Arrays.asList(bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(bikeLight));
        Assert.assertEquals(cartPage.quantity(bikeLight), "1");
    }

    @Test(priority = 33, description = "TC_033")
    public void removeAllProducts() {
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
        cartPage.clickRemoveButton(backpack);
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        cartPage.clickRemoveButton(bikeLight);
        wait.until(d -> productsPage.cartCount() == 0);
        Assert.assertEquals(productsPage.cartCount(), 0);
        wait.until(d -> cartPage.items.isEmpty());
        Assert.assertTrue(cartPage.items.isEmpty());
    }

    @Test(priority = 34, description = "TC_034")
    public void continueShopping() {
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        cartPage.clickContinueShoppingButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
    }

    @Test(priority = 35, description = "TC_035")
    public void proceedToCheckout() {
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
    }

    @Test(priority = 37, description = "TC_037")
    public void cartPriceMatchesProductPrice() {
        String expectedPrice = productsPage.productPrice(backpack);
        productsPage.clickProductButton(backpack);
        wait.until(d -> productsPage.productButton(backpack).getText().equals("Remove"));
        Assert.assertEquals(productsPage.productButton(backpack).getText(), "Remove");
        wait.until(d -> productsPage.cartCount() == 1);
        Assert.assertEquals(productsPage.cartCount(), 1);
        productsPage.clickCartIcon();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        Assert.assertEquals(cartPage.price(backpack), expectedPrice);
    }

    @Test(priority = 38, description = "TC_038")
    public void cartRetainsProductsAfterRefresh() {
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
        driver.navigate().refresh();
        wait.until(ExpectedConditions.textToBePresentInElement(cartPage.title, "Your Cart"));
        Assert.assertEquals(cartPage.title.getText(), "Your Cart");
        wait.until(d -> productsPage.cartCount() == 2);
        Assert.assertEquals(productsPage.cartCount(), 2);
        wait.until(d -> cartPage.names().equals(Arrays.asList(backpack, bikeLight)));
        Assert.assertEquals(cartPage.names(), Arrays.asList(backpack, bikeLight));
        Assert.assertEquals(cartPage.quantity(backpack), "1");
        Assert.assertEquals(cartPage.quantity(bikeLight), "1");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
