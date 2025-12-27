package specBuilder;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadProperty {
	
	public String getProperty(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("./Property_file/testdata.properties");
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(key);
		return value;
	}
	
public String getoutputProperty(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("./Property_file/output.properties");
		Properties p = new Properties();
		p.load(fis);
		String value = p.getProperty(key);
		return value;
		
	}
String filePath = "configdata.properties";

public String getProperty1(String key) {
    Properties prop = new Properties();
    try {
        prop.load(new FileInputStream(filePath));
    } catch (IOException e) {
        e.printStackTrace();
    }
    return prop.getProperty(key);
}

}
