package pageobjectmodel;

import com.muthu.BaseClass;
import interfaceelements.CartInterFaceElement;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;

import java.time.Duration;

public class CartPage extends BaseClass implements CartInterFaceElement {

    @FindBy(xpath = addcart_xpath)
    private static WebElement addcart;

    @FindBy(xpath = button_xpath)
    private static WebElement button;

    @FindBy(xpath = name_xpath)
    private static WebElement name;

    @FindBy(xpath = country_xpath)
    private static WebElement country;

    @FindBy(xpath = city_xpath)
    private static WebElement city;

    @FindBy(xpath = card_xpath)
    private static WebElement card;

    @FindBy(xpath = month_xpath)
    private static WebElement month;

    @FindBy(xpath = year_xpath)
    private static WebElement year;

    @FindBy(xpath = purchase_xpath)
    private static WebElement purchase;

    public CartPage() {
        PageFactory.initElements(driver, this);
    }

    public static void validCart() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        clickElement(addcart);
        Thread.sleep(2000);
        clickElement(button);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        passInput(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
        passInput(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
        passInput(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
        passInput(card, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("card"));
        passInput(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
        passInput(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
        Thread.sleep(2000);
        clickElement(purchase);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
        takeScreenshot();
    }
}
