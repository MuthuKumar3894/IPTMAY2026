package runner;

import com.muthu.BaseClass;
import pageobjectmanager.PageObjectManager;

import java.time.Duration;

public class TestRunner extends BaseClass {
    public static void main(String[] args) throws InterruptedException {
        launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
        PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
        PageObjectManager.getPageObjectManager().getSearchProduct().validSearch();
        PageObjectManager.getPageObjectManager().getCartPage().validCart();
    }
}