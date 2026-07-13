package utility;

import org.junit.Assert;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {
    private static FileInputStream fileInputStream;
    private static Properties properties;

    public static void setUpProperty() {
        File file = new File("C:\\Users\\vigne\\IdeaProjects\\Maven_Task1\\src\\main\\resources\\TestData.properties");
        try {
            fileInputStream = new FileInputStream(file);
            properties = new Properties();
            properties.load(fileInputStream);
        } catch (FileNotFoundException e) {
            Assert.fail("Error occur during file load");
        } catch (IOException e) {
            Assert.fail("Error occur during file read");
        }
    }

    public static String getProperty(String value) {
        setUpProperty();
        String property = properties.getProperty(value);
        return property;
    }
}
