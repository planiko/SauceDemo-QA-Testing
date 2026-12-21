package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends BaseTest {

    public ProductsPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(className = "inventory_item")
    public List<WebElement> products;

    @FindBy(className = "inventory_item_name")
    public List<WebElement> productNames;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy(className = "product_sort_container")
    public WebElement sortDropdown;

    @FindBy(className = "shopping_cart_link")
    public WebElement cartIcon;

    @FindBy(className = "shopping_cart_badge")
    public List<WebElement> cartBadge;

    public WebElement product(String productName) {
        for (WebElement product : products) {
            if (product.findElement(By.className("inventory_item_name")).getText().equals(productName)) {
                return product;
            }
        }
        throw new NoSuchElementException(productName);
    }

    public void clickProductName(String productName) {
        product(productName).findElement(By.className("inventory_item_name")).click();
    }

    public void clickProductImage(String productName) {
        product(productName).findElement(By.cssSelector(".inventory_item_img img")).click();
    }

    public WebElement productButton(String productName) {
        return product(productName).findElement(By.tagName("button"));
    }

    public void clickProductButton(String productName) {
        productButton(productName).click();
    }

    public String productNameText(String productName) {
        return product(productName).findElement(By.className("inventory_item_name")).getText();
    }

    public String productPrice(String productName) {
        return product(productName).findElement(By.className("inventory_item_price")).getText();
    }

    public void selectSortOption(String option) {
        Select select = new Select(sortDropdown);
        select.selectByVisibleText(option);
    }

    public List<String> names() {
        List<String> names = new ArrayList<>();
        for (WebElement name : productNames) {
            names.add(name.getText());
        }
        return names;
    }

    public List<Double> prices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement price : productPrices) {
            prices.add(Double.parseDouble(price.getText().replace("$", "")));
        }
        return prices;
    }

    public int cartCount() {
        if (cartBadge.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(cartBadge.get(0).getText());
    }

    public void clickCartIcon() {
        cartIcon.click();
    }
}
