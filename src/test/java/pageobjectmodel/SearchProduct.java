package pageobjectmodel;

import com.muthu.BaseClass;
import interfaceelements.SearchInterFaceElement;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;

public class SearchProduct extends BaseClass implements SearchInterFaceElement {
    @FindBy(xpath = laptop_xpath)
    private static WebElement laptop;

    @FindBy(xpath = dell_xpath)
    private static WebElement dell;

    @FindBy(xpath = cart_Xpath)
    private static WebElement cart;

    public SearchProduct() {
        PageFactory.initElements(driver, this);
    }

    public static void validSearch() throws InterruptedException {
        Thread.sleep(2000);
        clickElement(laptop);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        clickElement(dell);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        clickElement(cart);
        Thread.sleep(2000);
        alertAccept("accept");
    }
}
