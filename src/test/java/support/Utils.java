package support;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;

public class Utils {

    public static AppiumDriver startDriver(String activity) throws Exception {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setDeviceName("Pixel 6")
                .setPlatformVersion("16")
                .setUdid("26141FDF6005V9")
                .setAppPackage("br.virtus.jfl.amiot")
                .setAppActivity(activity)
                .setNoReset(true)
                .setFullReset(false)
                .setAutoGrantPermissions(true)
                .setNewCommandTimeout(Duration.ofSeconds(120))
                .disableWindowAnimation();

        return new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
    }

    public static void quitDriver(AppiumDriver driver, WebDriverWait wait) {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
        wait = null;
    }

    public static WebElement getElementById(WebDriverWait wait, String id){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
    }

    public static WebElement getElementByxPath(WebDriverWait wait, String xPath){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xPath)));
    }

    public static void scrollAndClickByIndex(AppiumDriver driver, String className, int instance) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().className(\"" + className + "\").instance(" + instance + "))"
        )).click();
    }

    public static void scrollAndClickByText(AppiumDriver driver, String text) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().text(\"" + text + "\"))"
        )).click();
    }

    public static void scrollAndClickById(AppiumDriver driver, String id) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"" + id + "\"))"
        )).click();
    }

    public static WebElement getElementByBy(WebDriverWait wait, By elementBy) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(elementBy));
    }

    public static boolean isStringPresent(AppiumDriver driver, String busca) {
        String xmlDaTela = driver.getPageSource();
        return xmlDaTela.contains(busca);
    }

}