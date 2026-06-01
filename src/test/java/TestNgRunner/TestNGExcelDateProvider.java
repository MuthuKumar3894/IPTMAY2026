package TestNgRunner;

import Utility.ExcelUtility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.time.Duration;

public class TestNGExcelDateProvider {
    WebDriver driver;

    @DataProvider(name = "dataProviderMethod")

    public Object[][] dataProviderMethod(){
        String filepath = System.getProperty("user.dir") + "\\Users\\muthu\\Sheet1.xlsx";
        String sheetName = "data";
        return ExcelUtility.getExcelData(filepath, sheetName);
    }
    @Test(dataProvider = "dataProviderMethod")
    public void testMethod(String username, String password){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.findElement(By.name("username")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.xpath("//button[@type = 'submit']")).click();
        System.out.println("username :" + username + "Password :" + password);
    }
}
