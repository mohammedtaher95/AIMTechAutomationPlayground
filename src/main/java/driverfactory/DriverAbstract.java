package driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Capabilities;

public abstract class DriverAbstract {

    protected WebDriver driver;

    public abstract Capabilities getOptions();

    public abstract WebDriver startDriver();

}
