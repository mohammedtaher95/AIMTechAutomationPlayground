package mobileTests;

import driverfactory.mobiledriver.MobileDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class FirstMobileTest {

    MobileDriver mobileDriver;

    @BeforeClass
    public void setUp(){
        mobileDriver = new MobileDriver("Android");
    }

    @Test
    public void testMethod(){

        WebDriverWait wait = new WebDriverWait(mobileDriver.getDriver(), Duration.ofSeconds(20));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("com.android.deskclock:id/clock_onoff")));
        Assert.assertTrue(element.isDisplayed());
        element.click();
//        WebElement element = mobileDriver
//                .getDriver()
//                .findElement(AppiumBy.xpath("(//android.widget.Switch[@resource-id=\"com.android.deskclock:id/clock_onoff\"])[1]"));
//        element.click();
    }

    @AfterClass
    public void tearDown(){
        mobileDriver.quitDriver();
    }
}
