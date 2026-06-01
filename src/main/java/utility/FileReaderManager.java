package utility;

import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {
    private static FileInputStream fileInputStream;
    private static Properties property;

    public static void setupProperty(){
        File file = new File ("C:\\Users\\muthu\\IdeaProjects\\MavenProject\\src\\main\\resources\\TestDate.properties");
        try{
            fileInputStream = new FileInputStream(file);
            property = new Properties();
            property.load(fileInputStream);
        } catch (FileNotFoundException e) {
            Assert.fail("ERROR : OCCURE DURING FILE LOADING");
        } catch (IOException e) {
            Assert.fail("ERROR : OCCURE DURING FILE LOADING");
        }
    }
    public static String getDataProperty(String value){
        setupProperty();
        String date = property.getProperty(value);
        return date;
    }

}
