package TestNgRunner;


import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {

    @Test
    public void testAssert() {
        String actual = "Muthu";
        String expected = "Muthu";
    Assert.assertEquals(actual, expected);

        System.out.println("Validation Done");
    }
}