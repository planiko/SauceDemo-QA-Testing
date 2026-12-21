package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class LoginPage extends BaseTest {

    public LoginPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    public WebElement usernameField;

    @FindBy(id = "password")
    public WebElement passwordField;

    @FindBy(id = "login-button")
    public WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    public WebElement errorMessage;

    public void inputUsername(String value) {
        usernameField.clear();
        usernameField.sendKeys(value);
    }

    public void inputPassword(String value) {
        passwordField.clear();
        passwordField.sendKeys(value);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
}
