package utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class PropertiesManager {

    public static Properties frameworkConfig;
    public static Properties androidCapabilities;
    public static Properties iosCapabilities;

    public static void initializeProperties() {

        FileInputStream propertiesFile = null;
        FileInputStream androidCapabilitiesFile = null;
        FileInputStream iosCapabilitiesFile = null;
        try {
            propertiesFile = new FileInputStream("src/main/resources/configurations.properties");
            androidCapabilitiesFile = new FileInputStream("src/main/resources/AndroidCapabilities.properties");
            iosCapabilitiesFile = new FileInputStream("src/main/resources/IOSCapabilities.properties");

            frameworkConfig = new Properties();
            androidCapabilities = new Properties();
            iosCapabilities = new Properties();

            frameworkConfig.load(propertiesFile);
            androidCapabilities.load(androidCapabilitiesFile);
            iosCapabilities.load(iosCapabilitiesFile);

        } catch (FileNotFoundException e) {
            System.out.println("Configurations File is not found " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Unable to load the configurations file " + e.getMessage());
        }
    }
}
