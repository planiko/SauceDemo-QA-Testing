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

public class LoginTest extends BaseTest {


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

    }

    @Test(priority = 1, description = "TC_001")
    public void loginWithValidCredentials() {
        logIn();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/inventory.html");
    }

    @Test(priority = 3, description = "TC_003")
    public void loginWithInvalidUsername() {
        loginPage.inputUsername(excelReader.getStringData("Login", 7, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 4, description = "TC_004")
    public void loginWithInvalidPassword() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 7, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 5, description = "TC_005")
    public void loginWithInvalidCredentials() {
        loginPage.inputUsername(excelReader.getStringData("Login", 7, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 7, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 6, description = "TC_006")
    public void loginWithLockedOutUser() {
        loginPage.inputUsername(excelReader.getStringData("Login", 2, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 2, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Sorry, this user has been locked out.");
    }

    @Test(priority = 7, description = "TC_007")
    public void loginWithEmptyUsername() {
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username is required");
    }

    @Test(priority = 8, description = "TC_008")
    public void loginWithEmptyPassword() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Password is required");
    }

    @Test(priority = 9, description = "TC_009")
    public void loginWithEmptyCredentials() {
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username is required");
    }

    @Test(priority = 10, description = "TC_010")
    public void loginWithUppercaseUsername() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0).toUpperCase(java.util.Locale.ROOT));
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 11, description = "TC_011")
    public void loginWithUppercasePassword() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1).toUpperCase(java.util.Locale.ROOT));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 12, description = "TC_012")
    public void loginWithTrailingSpace() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0) + " ");
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(priority = 13, description = "TC_013")
    public void loginAfterFailedAttempt() {
        loginPage.inputUsername(excelReader.getStringData("Login", 1, 0));
        loginPage.inputPassword(excelReader.getStringData("Login", 7, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.visibilityOf(loginPage.loginButton));
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
        Assert.assertEquals(driver.getCurrentUrl(), "https://www.saucedemo.com/");
        wait.until(ExpectedConditions.visibilityOf(loginPage.errorMessage));
        Assert.assertEquals(loginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        Assert.assertEquals(productsPage.title.getText(), "Products");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
