package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

public class PGMsPage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By tabPGM = AppiumBy.xpath("//android.widget.TextView[@text='PGM']");
    private By pgm1 = AppiumBy.xpath("(//android.widget.Switch[@resource-id=\"br.virtus.jfl.amiot:id/pgm_toggle\"])[1]");
    private By pgm2 = AppiumBy.xpath("(//android.widget.Switch[@resource-id=\"br.virtus.jfl.amiot:id/pgm_toggle\"])[2]");
    private By pgm3 = AppiumBy.xpath("(//android.widget.Switch[@resource-id=\"br.virtus.jfl.amiot:id/pgm_toggle\"])[3]");
    private By pgm4 = AppiumBy.xpath("(//android.widget.Switch[@resource-id=\"br.virtus.jfl.amiot:id/pgm_toggle\"])[4]");

    public PGMsPage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void acessarAbaPGM() {
        Utils.getElementByBy(wait, tabPGM).click();
    }

    public void ativarPGMs() {
        Utils.getElementByBy(wait, pgm1).click();
        Utils.getElementByBy(wait, pgm2).click();
        Utils.getElementByBy(wait, pgm3).click();
        Utils.getElementByBy(wait, pgm4).click();
    }

}
