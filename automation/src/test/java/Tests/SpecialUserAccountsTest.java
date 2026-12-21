package Tests;

import Base.BaseTest;
import Pages.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.UnhandledAlertException;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class SpecialUserAccountsTest extends BaseTest {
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
        productDetailsPage = new ProductDetailsPage();
        cartPage = new CartPage();
        checkoutInformationPage = new CheckoutInformationPage();
        checkoutOverviewPage = new CheckoutOverviewPage();
        menuPage = new MenuPage();
        backpack = "Sauce Labs Backpack";
    }

    @Test(priority = 75, description = "TC_075")
    public void openCorrectDetailsAsProblemUser() {
        logIn(excelReader.getStringData("Login", 3, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        productsPage.clickProductName(backpack);
        wait.until(ExpectedConditions.visibilityOf(productDetailsPage.productName));
        Assert.assertEquals(productDetailsPage.productName.getText(), backpack);
    }

    @Test(priority = 78, description = "TC_078")
    public void checkoutAsProblemUser() {
        logIn(excelReader.getStringData("Login", 3, 0));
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
        Assert.assertEquals(checkoutInformationPage.firstNameField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 0));
        Assert.assertEquals(checkoutInformationPage.lastNameField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 1));
        Assert.assertEquals(checkoutInformationPage.postalCodeField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 2));
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
    }

    @Test(priority = 79, description = "TC_079")
    public void sortByPriceAsErrorUser() {
        logIn(excelReader.getStringData("Login", 5, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        List<Double> expectedOrder = productsPage.prices();
        Collections.sort(expectedOrder);
        Assert.assertEquals(expectedOrder.size(), 6);
        try {
            productsPage.selectSortOption("Price (low to high)");
            wait.until(d -> productsPage.prices().equals(expectedOrder));
            Assert.assertEquals(productsPage.prices(), expectedOrder);
        } catch (UnhandledAlertException e) {
            Assert.fail("Unexpected sorting alert: " + e.getAlertText(), e);
        }
    }

    @Test(priority = 83, description = "TC_083")
    public void checkoutAsErrorUser() {
        logIn(excelReader.getStringData("Login", 5, 0));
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
        Assert.assertEquals(checkoutInformationPage.firstNameField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 0));
        Assert.assertEquals(checkoutInformationPage.lastNameField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 1));
        Assert.assertEquals(checkoutInformationPage.postalCodeField.getAttribute("value"), excelReader.getStringData("Checkout", 1, 2));
        checkoutInformationPage.clickContinueButton();
        wait.until(ExpectedConditions.textToBePresentInElement(checkoutOverviewPage.title, "Checkout: Overview"));
        Assert.assertEquals(checkoutOverviewPage.title.getText(), "Checkout: Overview");
    }

    @Test(priority = 89, description = "TC_089")
    public void productPricesMatchForStandardAndVisualUser() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        List<String> names = productsPage.names();
        Assert.assertEquals(names.size(), 6);
        List<String> prices = new ArrayList<>();
        for (String name : names) {
            prices.add(productsPage.productPrice(name));
        }
        menuPage.clickMenuButton();
        wait.until(ExpectedConditions.elementToBeClickable(menuPage.logoutLink));
        menuPage.clickLogoutLink();
        wait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/"));
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        logIn(excelReader.getStringData("Login", 6, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        Assert.assertEquals(productsPage.names().size(), names.size());
        for (int i = 0; i < names.size(); i++) {
            Assert.assertEquals(productsPage.productPrice(names.get(i)), prices.get(i), names.get(i));
        }
    }

    @Test(priority = 90, description = "TC_090")
    public void visualUserPricesRemainAfterRefresh() {
        logIn(excelReader.getStringData("Login", 6, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        List<String> names = productsPage.names();
        Assert.assertEquals(names.size(), 6);
        List<String> prices = new ArrayList<>();
        for (String name : names) {
            prices.add(productsPage.productPrice(name));
        }
        driver.navigate().refresh();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        Assert.assertEquals(productsPage.names().size(), names.size());
        for (int i = 0; i < names.size(); i++) {
            Assert.assertEquals(productsPage.productPrice(names.get(i)), prices.get(i), names.get(i));
        }
    }

    @Test(priority = 91, description = "TC_091")
    public void visualUserPricesHaveTwoDecimalPlaces() {
        logIn(excelReader.getStringData("Login", 6, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        Assert.assertEquals(productsPage.productPrices.size(), 6);
        for (WebElement price : productsPage.productPrices) {
            Assert.assertTrue(price.getText().matches("\\$[0-9]+\\.[0-9]{2}"), price.getText());
        }
    }

    @Test(priority = 92, description = "TC_092")
    public void sortPriceAscendingAsVisualUser() {
        logIn(excelReader.getStringData("Login", 6, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        productsPage.selectSortOption("Price (low to high)");
        wait.until(d -> productsPage.productPrices.size() == 6);
        List<Double> actualOrder = productsPage.prices();
        Assert.assertEquals(actualOrder.size(), 6);
        List<Double> expectedOrder = new ArrayList<>(actualOrder);
        Collections.sort(expectedOrder);
        Assert.assertEquals(actualOrder, expectedOrder);
    }

    @Test(priority = 93, description = "TC_093")
    public void sortPriceDescendingAsVisualUser() {
        logIn(excelReader.getStringData("Login", 6, 0));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        productsPage.selectSortOption("Price (high to low)");
        wait.until(d -> productsPage.productPrices.size() == 6);
        List<Double> actualOrder = productsPage.prices();
        Assert.assertEquals(actualOrder.size(), 6);
        List<Double> expectedOrder = new ArrayList<>(actualOrder);
        Collections.sort(expectedOrder, Collections.reverseOrder());
        Assert.assertEquals(actualOrder, expectedOrder);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
