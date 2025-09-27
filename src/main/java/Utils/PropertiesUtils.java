package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesUtils {

    Properties prop = new Properties();

    InputStream input = null;
    {
        try {
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
           // input = getClass().getClassLoader().getResourceAsStream("config.properties");

            prop.load(fis);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
