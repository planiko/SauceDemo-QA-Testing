package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class CheckoutOverviewPage extends BaseTest {

    public CheckoutOverviewPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    public WebElement title;

    @FindBy(className = "inventory_item_price")
    public List<WebElement> productPrices;

    @FindBy(className = "summary_subtotal_label")
    public WebElement itemTotal;

    @FindBy(className = "summary_tax_label")
    public WebElement tax;

    @FindBy(className = "summary_total_label")
    public WebElement total;

    @FindBy(id = "finish")
    public WebElement finishButton;

    public double itemTotalAmount() {
        return Double.parseDouble(itemTotal.getText().replace("Item total: $", ""));
    }

    public double taxAmount() {
        return Double.parseDouble(tax.getText().replace("Tax: $", ""));
    }

    public double totalAmount() {
        return Double.parseDouble(total.getText().replace("Total: $", ""));
    }

    public void clickFinishButton() {
        finishButton.click();
    }
}
