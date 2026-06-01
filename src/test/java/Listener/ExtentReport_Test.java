package Listener;

import com.aventstack.extentreports.ExtentTest;
import com.muthu.BaseClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import java.io.IOException;

public class ExtentReport_Test {

    public static ExtentTest extentTest;

    @BeforeSuite
    public void extentTestReportStartup() throws IOException{
        BaseClass base = new BaseClass(){
        };
        @AfterSuite
                public void extentReportEnd(){

        }

    }

}
