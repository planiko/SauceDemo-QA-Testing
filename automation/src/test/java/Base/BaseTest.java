package Base;

import Pages.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeClass;
import java.io.IOException;

public class BaseTest {
    public static WebDriver driver;
    public LoginPage loginPage;
    public ProductsPage productsPage;
    public ProductDetailsPage productDetailsPage;
    public CartPage cartPage;
    public CheckoutInformationPage checkoutInformationPage;
    public CheckoutOverviewPage checkoutOverviewPage;
    public OrderConfirmationPage orderConfirmationPage;
    public MenuPage menuPage;
    public LazyLoadPage lazyLoadPage;
    public ExcelReader excelReader;
    public WebDriverWait wait;

    @BeforeClass
    public void setUp() throws IOException {
        WebDriverManager.chromedriver().setup();
        excelReader = new ExcelReader("TestData.xlsx");
    }

    public void logIn() {
        logIn(excelReader.getStringData("Login", 1, 0));
    }

    public void logIn(String username) {
        loginPage.inputUsername(username);
        loginPage.inputPassword(excelReader.getStringData("Login", 1, 1));
        loginPage.clickLoginButton();
        wait.until(ExpectedConditions.urlContains("/inventory.html"));
        wait.until(ExpectedConditions.textToBePresentInElement(productsPage.title, "Products"));
        wait.until(ExpectedConditions.visibilityOfAllElements(productsPage.products));
    }

    public void fillCheckoutInformation() {
        checkoutInformationPage.inputFirstName(excelReader.getStringData("Checkout", 1, 0));
        checkoutInformationPage.inputLastName(excelReader.getStringData("Checkout", 1, 1));
        checkoutInformationPage.inputPostalCode(excelReader.getStringData("Checkout", 1, 2));
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'end'});", element);
    }
}
