package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ProductDetailsPage extends BaseTest {

    public ProductDetailsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "inventory_details_name")
    public WebElement productName;

    @FindBy(className = "inventory_details_price")
    public WebElement productPrice;

    @FindBy(id = "back-to-products")
    public WebElement backButton;

    @FindBy(css = ".inventory_details_desc_container button")
    public WebElement cartButton;

    public void clickBackButton() {
        backButton.click();
    }

    public void clickCartButton() {
        cartButton.click();
    }
}
