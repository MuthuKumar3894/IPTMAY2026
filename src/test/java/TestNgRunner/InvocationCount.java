package TestNgRunner;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class InvocationCount {
            WebDriver driver;

            @Test(invocationCount = 5)
            public void invocationCountTest(){
                driver = new ChromeDriver();
                driver.get("https://www.facebook.com/");
                driver.quit();
                System.out.println("InvocationCount is successful");
    }
}
