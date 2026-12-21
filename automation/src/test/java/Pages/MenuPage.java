package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import java.util.List;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class MenuPage extends BaseTest {

    public MenuPage() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "react-burger-menu-btn")
    public WebElement menuButton;

    @FindBy(id = "react-burger-cross-btn")
    public WebElement closeButton;

    @FindBy(id = "logout_sidebar_link")
    public WebElement logoutLink;

    @FindBy(id = "reset_sidebar_link")
    public WebElement resetLink;

    @FindBy(xpath = "//a[normalize-space(.)='Dynamic Catalog'] | //button[normalize-space(.)='Dynamic Catalog'] | //*[@role='button' and normalize-space(.)='Dynamic Catalog'] | //*[normalize-space(text())='Dynamic Catalog']")
    public List<WebElement> dynamicCatalogLinks;

    @FindBy(xpath = "//a[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'lazy load') or contains(@href,'lazy')] | //button[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'lazy load')] | //*[@role='menuitem' and contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'lazy load')] | //*[translate(normalize-space(text()),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')='lazy load']")
    public List<WebElement> lazyLoadLinks;

    public void clickMenuButton() {
        menuButton.click();
    }

    public void clickCloseButton() {
        closeButton.click();
    }

    public void clickLogoutLink() {
        logoutLink.click();
    }

    public void clickResetLink() {
        resetLink.click();
    }

    public WebElement visibleMenuItem(List<WebElement> links) {
        for (WebElement link : links) {
            if (link.isDisplayed() && link.isEnabled()) {
                return link;
            }
        }
        return null;
    }
}
