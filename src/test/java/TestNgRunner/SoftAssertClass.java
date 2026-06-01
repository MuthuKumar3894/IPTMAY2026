package TestNgRunner;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertClass {

    @Test
    public void testSoftAssert(){
        String actual = "Muthu";
        String expected = "kumar";

        SoftAssert soft = new SoftAssert();
        soft.assertEquals(actual, expected);

        System.out.println("Validation is Done");
    }
}
