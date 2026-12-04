package driverfactory;

import assertions.hardassertions.HardAssertions;
import browseractions.BrowserActions;
import elementactions.ElementActions;
import listeners.webdriver.DriverListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.Reporter;

import java.net.MalformedURLException;
import java.net.URL;

import static utilities.PropertiesManager.frameworkConfig;

public class Driver {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private String browserType;

    public Driver() {
        String executionType = frameworkConfig.getProperty("executionType");
        String parallelExecution = frameworkConfig.getProperty("parallelExecution");

        try {
            if (parallelExecution.equalsIgnoreCase("OFF")) {
                browserType = frameworkConfig.getProperty("BrowserType");
            } else {
                browserType = Reporter.getCurrentTestResult().getTestClass().getXmlTest()
                        .getParameter("browserName");
            }
        } catch (NullPointerException e) {
            browserType = frameworkConfig.getProperty("BrowserType");
        }


        if (executionType.equalsIgnoreCase("Local")) {
            localDriverInit(browserType);
        } else if (executionType.equalsIgnoreCase("Remote")) {
            remoteDriverInit(browserType);
        } else {
            throw new IllegalArgumentException("Unsupported execution type: " + executionType);
        }
    }

    private void localDriverInit(String browserType) {
        WebDriver undecoratedDriver = getDriverFactory(browserType).startDriver();
        initializeDriver(undecoratedDriver, browserType);
    }

    private void initializeDriver(WebDriver undecoratedDriver, String browserType) {
        driver.set(new EventFiringDecorator<>(WebDriver.class, new DriverListener(undecoratedDriver)).decorate(undecoratedDriver));
        System.out.println("Starting the execution via " + browserType + " driver");

        if (!frameworkConfig.getProperty("BaseUrl").isEmpty()) {
            driver.get().navigate().to(frameworkConfig.getProperty("BaseUrl"));
        }
    }

    private void initializeRemoteDriver(RemoteWebDriver undecoratedDriver, String browserType) {
        driver.set(new EventFiringDecorator<>(RemoteWebDriver.class, new DriverListener(undecoratedDriver)).decorate(undecoratedDriver));
        System.out.println("Starting the execution via " + browserType + " driver");

        if (!frameworkConfig.getProperty("BaseUrl").isEmpty()) {
            driver.get().navigate().to(frameworkConfig.getProperty("BaseUrl"));
        }
    }

    private void remoteDriverInit(String browserType) {
        try {
            RemoteWebDriver remoteWebDriver = new RemoteWebDriver(
                    new URL("http://localhost:4444/"),
                    getDriverFactory(browserType).getOptions());
            remoteWebDriver.manage().window().maximize();
            initializeRemoteDriver(remoteWebDriver, browserType);
        } catch (MalformedURLException e) {
            throw new IllegalStateException("Unable to create Remote Driver", e);
        }
    }


    private DriverAbstract getDriverFactory(String browserType) {
        switch (browserType.toLowerCase()) {
            case "chrome":
                return new ChromeDriverFactory();
            case "firefox":
                return new FirefoxDriverFactory();
            case "edge":
                return new EdgeDriverFactory();
            default:
                throw new IllegalArgumentException("Unsupported browser type: " + browserType);
        }
    }

    public WebDriver getDriver() {
        return driver.get();
    }

    public void quit() {
        if (driver != null) {
            driver.get().quit();
            driver.remove();
        }
    }

    public ElementActions element() {
        return new ElementActions(driver.get());
    }

    public BrowserActions browser() {
        return new BrowserActions(driver.get());
    }

    public HardAssertions expectThat() {
        return new HardAssertions(driver.get());
    }
}
