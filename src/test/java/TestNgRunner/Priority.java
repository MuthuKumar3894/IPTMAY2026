package TestNgRunner;

import org.testng.annotations.*;

public class Priority {
    @Test(priority = -2)
    public void lauchBrowser(){
        System.out.println("Browser has been launched");
    }

    @Test(priority = 2)
    public void loginWebsite(){
        System.out.println("Website has been logged in");
    }

    @Test(priority = -1)
    public void searchProduct(){
        System.out.println("Product has been searched");
    }

    @Test(priority = 1)
    public void placeOrder(){
        System.out.println("Order has been placed");
    }
}