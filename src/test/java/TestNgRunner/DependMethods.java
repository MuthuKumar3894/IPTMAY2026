package TestNgRunner;

import org.testng.annotations.Test;

public class DependMethods {

    @Test
    public void mumbai(){
        System.out.println("Won 3");
    }
    @Test
    public void chennai(){
        System.out.println("Won 4");
    }
    @Test (dependsOnMethods = {"chennai", "mumbai"})
    public void kolkata(){
        System.out.println("Won 1");
    }
}
