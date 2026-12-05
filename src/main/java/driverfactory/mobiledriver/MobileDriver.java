package driverfactory.mobiledriver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.openqa.selenium.WebDriver;

import java.net.URL;

import static utilities.PropertiesManager.*;

public class MobileDriver {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    public MobileDriver(String platformName){
        initDriver(platformName);
    }

    private void initDriver(String platform) {
          // web | android | ios
        WebDriver driver = switch (platform.toLowerCase()) {
            case "android" -> buildAndroidDriver();
            case "ios" -> buildIOSDriver();
            default -> throw new IllegalArgumentException("Unsupported platform: " + platform);
        };
        DRIVER.set(driver);
    }

    private static WebDriver buildAndroidDriver() {
        try {
            UiAutomator2Options options = new UiAutomator2Options();
            options.setDeviceName("Huawei P30 Pro");
            options.setPlatformName(androidCapabilities.getProperty("platformName"));
            options.setPlatformVersion(androidCapabilities.getProperty("platformVersion"));
            options.setAutomationName(androidCapabilities.getProperty("automationName"));
            options.setAppPackage("com.android.deskclock");
            options.setAppActivity("com.android.deskclock.AlarmsMainActivity");
            options.setNoReset(true);

            AndroidDriver androidDriver = new AndroidDriver(new URL("http://" + frameworkConfig.getProperty("appiumServerIP") + ":" + frameworkConfig.getProperty("appiumServerPort") + "/"), options);
            assert androidDriver != null;
            return androidDriver;
        } catch (Exception e) {
            System.err.println("Error building Android driver: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
    private static WebDriver buildIOSDriver() {
        try {
            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName(iosCapabilities.getProperty("iosDeviceName"));
            options.setApp(iosCapabilities.getProperty("iosAppPath"));
            // String serverUrl = ConfigReader.get("appiumServerUrl");
            return new IOSDriver(new URL("http://" + frameworkConfig.getProperty("appiumServerIP") + ":" + frameworkConfig.getProperty("appiumServerPort") + "/"), options);
        } catch (Exception e) { throw new RuntimeException(e); }
    }
    public WebDriver getDriver() { return DRIVER.get(); }
    public void quitDriver() {
        if (DRIVER.get() != null) { DRIVER.get().quit(); DRIVER.remove(); }
    }

}
