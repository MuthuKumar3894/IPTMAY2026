package TestNgRunner;

import org.testng.annotations.Test;

public class GroupsFeature {

   @Test(groups = "Animal")
    public void lion(){
        System.out.println("Animal Lion");
    }

    @Test(groups = "Animal")
    public void tiger(){
        System.out.println("Animal Tiger");
    }
    @Test(groups = "Bird")
    public void parrot(){
        System.out.println("Bird Parrot");
    }
    @Test(groups = "Electronic")
    public void tv(){
        System.out.println("TV Electronics");
    }
}
