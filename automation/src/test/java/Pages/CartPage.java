package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BaseTest {

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(className = "cart_item")
    public List<WebElement> items;

    @FindBy(id = "continue-shopping")
    public WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    public WebElement checkoutButton;

    public WebElement item(String productName) {
        for (WebElement item : items) {
            if (item.findElement(By.className("inventory_item_name")).getText().equals(productName)) {
                return item;
            }
        }
        throw new NoSuchElementException(productName);
    }

    public List<String> names() {
        List<String> names = new ArrayList<>();
        for (WebElement item : items) {
            names.add(item.findElement(By.className("inventory_item_name")).getText());
        }
        return names;
    }

    public String quantity(String productName) {
        return item(productName).findElement(By.className("cart_quantity")).getText();
    }

    public String price(String productName) {
        return item(productName).findElement(By.className("inventory_item_price")).getText();
    }

    public void clickRemoveButton(String productName) {
        item(productName).findElement(By.tagName("button")).click();
    }

    public void clickContinueShoppingButton() {
        continueShoppingButton.click();
    }

    public void clickCheckoutButton() {
        checkoutButton.click();
    }
}
