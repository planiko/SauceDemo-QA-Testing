package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class OrderConfirmationPage extends BaseTest {

    public OrderConfirmationPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(className = "complete-header")
    public WebElement confirmationMessage;

    @FindBy(id = "back-to-products")
    public WebElement backHomeButton;

    public void clickBackHomeButton() {
        backHomeButton.click();
    }
}
