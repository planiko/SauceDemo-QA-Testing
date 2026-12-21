package Pages;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class LazyLoadPage extends BaseTest {

    public LazyLoadPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(css = ".inventory_item, [data-test='inventory-item']")
    public List<WebElement> products;

    public By productCards = By.cssSelector(".inventory_item, [data-test='inventory-item']");

    public int numberOfProducts() {
        return products.size();
    }

    public void scrollToLastProduct() {
        scrollToElement(products.get(products.size() - 1));
    }
}
