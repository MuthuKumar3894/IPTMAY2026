package TestNgRunner;

import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class IgnoreFeature {

    @Ignore
    @Test
    public void lauchBrowser(){
        System.out.println("Browser has been launched");
    }

    @Test
    public void loginWebsite(){
        System.out.println("Website has been logged in");
    }

    @Test(enabled = false)
    public void searchProduct(){
        System.out.println("Product has been searched");
    }
}
