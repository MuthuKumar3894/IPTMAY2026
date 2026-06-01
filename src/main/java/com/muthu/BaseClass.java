package com.muthu;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.commons.io.FileUtils;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BaseClass {

        public static WebDriver driver;

        public static ExtentReports extentReports;
        public static File file;

        //Browser Launch
        protected static WebDriver launchBrowser(String browserName) {
            try {
                if (browserName.equalsIgnoreCase("chrome")) {
                    driver = new ChromeDriver();
                } else if (browserName.equalsIgnoreCase("firefox")) {
                    driver = new FirefoxDriver();
                } else if (browserName.equalsIgnoreCase("edge")) {
                    driver = new EdgeDriver();
                }
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH");
            }
            driver.manage().window().maximize();
            return driver;
        }

        //Get
        protected static void launchUrl(String url) {
            try {
                driver.get(url);
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
            }
        }

    protected static void clickOnElement(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");
        }
    }
    protected static void clickElement(WebElement element) {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");
        }
        }


        //SendKeys
        protected static void passInput(WebElement element, String value) {
            try {
                element.sendKeys(value);
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING VALUE PASSING");
            }
        }

        //Quit
        protected static void browserTerminate() {
            try {
                driver.quit();
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATE");
            }
        }

        //WindowHandles
        protected static void windowHandling(int num) {
            try {
                List<String> allWindow = new ArrayList<>(driver.getWindowHandles());
                driver.switchTo().window(allWindow.get(num));
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING WINDOW HANDLING");
            }
        }

        //Select
        protected static void selectOptions(WebElement element, String type, String value, int i) {
            Select select = new Select(element);
            try {
                if (type.equalsIgnoreCase("TEXT")) {
                    select.selectByVisibleText(value);
                } else if (type.equalsIgnoreCase("INDEX")) {
                    select.selectByIndex(i);
                } else if (type.equalsIgnoreCase("VALUE")) {
                    select.selectByValue(value);
                }
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING SELECT OPTIONS");
            }
        }

        //Navigate
        protected static void navigateFunction(String function) {
            try {
                if (function.equalsIgnoreCase("back")) {
                    driver.navigate().back();
                } else if (function.equalsIgnoreCase("forward")) {
                    driver.navigate().forward();
                } else if (function.equalsIgnoreCase("refresh")) {
                    driver.navigate().refresh();
                }
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING NAVIGATE FUNCTION");
            }
        }

        protected static void navigateBack(String value) {
            try {
                driver.navigate().to(value);
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING NAVIGATE TO FUNCTION");
            }
        }

        //Alert
        protected static void alertAccept(String function) {
            try {
                if (function.equalsIgnoreCase("accept")) {
                    driver.switchTo().alert().accept();
                } else if (function.equalsIgnoreCase("dismiss")) {
                    driver.switchTo().alert().dismiss();
                }
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING ALERT FUNCTION");
            }
        }

    //Dropdown
    protected static void dropDown(WebElement element, int i) {
        try {
            Select select = new Select(element);
            List<WebElement> options = select.getOptions();
            WebElement element1 = options.get(i);
            String text = element1.getText();
            System.out.println(text);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING DROPDOWN FUNCTION");
        }
    }

    protected static void dropDowns(WebElement element) {
        try {
            Select select = new Select(element);
            List<WebElement> options = select.getOptions();
            for (int i = 0; i < options.size(); i++) {
                String text = options.get(i).getText();
                System.out.println(text);
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING DROPDOWNS FUNCTION");
        }
    }

    //Action
    protected static WebElement findAction(WebElement element, String name) {
        try {
            Actions action = new Actions(driver);
            WebElement web = driver.findElement(By.xpath(name));
            action.moveToElement(web).perform();
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING MOVETOELEMENT ACTION");
        }
        return element;
    }

    //Javascript executor
    protected static WebElement javaExecutor(String name, String name1) {
        WebElement elements = null;
        try {
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            elements = driver.findElement(By.name(name));
            executor.executeScript(name1, name1);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING MOVETOELEMENT ACTION");
        }
        return elements;
    }

    //Is Selected, Enabled, Displayed
    protected static void elementsSelected(WebElement element, String value) {
        try {
            if (value.equalsIgnoreCase("IsSelected")) {
                boolean confirm = element.isSelected();
                if (confirm) {
                    System.out.println("Webelement is selected");
                } else {
                    System.out.println("Webelement is not selected");
                }
            } else if (value.equalsIgnoreCase("IsEnabled")) {
                boolean confirm = element.isEnabled();
                if (confirm) {
                    System.out.println("Webelement is enabled");
                } else {
                    System.out.println("Webelement is not enabled");
                }
            } else if (value.equalsIgnoreCase("IsDisplayed")) {
                boolean confirm = element.isDisplayed();
                if (confirm) {
                    System.out.println("Webelement is displayed");
                } else {
                    System.out.println("Webelement is not displayed");
                }
            }
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING ELEMENT SELECTED/ENABLED/DISPLAYED");
        }
    }

    //Get Title
    protected static void titleGet() {
        try {
            String title = BaseClass.driver.getTitle();
            System.out.println(title);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING GET TITLE");
        }
    }

    //Get Url
    protected static void urlGet() {
        try {
            String url = driver.getCurrentUrl();
            System.out.println(url);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING GET URL");
        }
    }

    //Implicit Wait
    protected static void waitImplicit(int mins) {
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(mins));
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING WAIT");
        }
    }
    //ScreenShot
    protected static void takeScreenshots() {
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File screenshotAs = screenshot.getScreenshotAs(OutputType.FILE);
            File file = new File("C:\\Users\\muthu\\demo.png");
            boolean newFile = file.createNewFile();
            FileUtils.copyFile(screenshotAs, file);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING WAIT");
        }
    }
    public static void extentReportStart(String location){

            try {
                extentReports = new ExtentReports();
                file = new File(location);
                ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
                extentReports.attachReporter(sparkReporter);
                extentReports.setSystemInfo("OS", System.getProperty("os"));
                extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));
            } catch (Exception e) {
                Assert.fail("ERROR : OCCURE DURING WAIT");
            }
    }
    public static void extentReportTearDown(String location) throws IOException {
        try {
            extentReports.flush();
            file = new File(location);
            Desktop.getDesktop().browse(file.toURI());
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING WAIT");
        }
    }
    public String takeScreenshot() throws IOException {
        File destfile = null;
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            String timestamp = new SimpleDateFormat("yyyy").format(new Date());
            File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
            destfile = new File("Screenshot\\.png" + "_" + timestamp + ".png");
            FileHandler.copy(scrfile, destfile);
        } catch (Exception e) {
            Assert.fail("ERROR : OCCURE DURING WAIT");
        }
        return destfile.getAbsolutePath();
    }
}
