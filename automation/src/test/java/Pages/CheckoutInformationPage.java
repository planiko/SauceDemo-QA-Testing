package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class CheckoutInformationPage extends BaseTest {

    public CheckoutInformationPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(id = "first-name")
    public WebElement firstNameField;

    @FindBy(id = "last-name")
    public WebElement lastNameField;

    @FindBy(id = "postal-code")
    public WebElement postalCodeField;

    @FindBy(id = "continue")
    public WebElement continueButton;

    @FindBy(id = "cancel")
    public WebElement cancelButton;

    @FindBy(css = "[data-test='error']")
    public WebElement errorMessage;

    public void inputFirstName(String value) {
        firstNameField.clear();
        firstNameField.sendKeys(value);
    }

    public void inputLastName(String value) {
        lastNameField.clear();
        lastNameField.sendKeys(value);
    }

    public void inputPostalCode(String value) {
        postalCodeField.clear();
        postalCodeField.sendKeys(value);
    }

    public void clickContinueButton() {
        continueButton.click();
    }

    public void clickCancelButton() {
        cancelButton.click();
    }
}
