package pageobjectmodel;

import com.muthu.BaseClass;
import interfaceelements.LoginInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;

import java.time.Duration;

public class LoginPage extends BaseClass implements LoginInterfaceElements {

    @FindBy(xpath = login_xpath)
    private static WebElement login;

    @FindBy(id = username_id)
    private static WebElement username;

    @FindBy(id = password_id)
    private static WebElement password;

    @FindBy(xpath = signin_xpath)
    private static WebElement signin;

    public LoginPage(){
        PageFactory.initElements(driver, this);
    }

    public static void validLogin() throws InterruptedException{
        clickOnElement(login);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        clickOnElement(signin);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }
}
