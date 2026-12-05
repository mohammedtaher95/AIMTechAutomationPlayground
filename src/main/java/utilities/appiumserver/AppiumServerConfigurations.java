package utilities.appiumserver;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServerHasNotBeenStartedLocallyException;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import java.io.File;
import java.io.IOException;

import static utilities.PropertiesManager.frameworkConfig;

public class AppiumServerConfigurations {

    protected static AppiumDriverLocalService service;

    private AppiumServerConfigurations() {

    }

    public static void startServer() {
        System.out.println("Starting Appium Server on Port 4723.......");
        service = new AppiumServiceBuilder()
              .withIPAddress(frameworkConfig.getProperty("appiumServerIP"))
              .usingPort(Integer.parseInt(frameworkConfig.getProperty("appiumServerPort")))
              .withAppiumJS(new File(frameworkConfig.getProperty("appiumJSFile")))
              .usingDriverExecutable(new File(frameworkConfig.getProperty("nodePath"))).build();
        try {
            service.start();
        } catch (AppiumServerHasNotBeenStartedLocallyException e) {
            System.out.println("Appium Server Error: " + e.getMessage());
            try {
                System.out.println("Installing Appium Server via NPM");
                Runtime.getRuntime().exec("npm install -g appium");
                Runtime.getRuntime().exec("appium setup");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }

    public static void stopServer() {
        System.out.println("Stopping Appium Server......");
        service.stop();
    }
}
