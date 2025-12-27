package specBuilder;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteProperty {

    String filePath = "configdata.properties"; // You can change file name

    public void writeProperty(String key, String value) {
        Properties prop = new Properties();

        try {
            // Load existing data
            prop.load(new java.io.FileInputStream(filePath));

            // Add new key-value
            prop.setProperty(key, value);

            // Save file
            prop.store(new FileOutputStream(filePath), "Updated property");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
