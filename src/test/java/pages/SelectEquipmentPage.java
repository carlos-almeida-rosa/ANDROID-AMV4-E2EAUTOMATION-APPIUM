package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

public class SelectEquipmentPage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By serialInputField = AppiumBy.id("br.virtus.jfl.amiot:id/etSerialNumber");
    private By moveToFillEquipmentCredentialsButton = AppiumBy.id("br.virtus.jfl.amiot:id/btConfirm");

    public SelectEquipmentPage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void preencherSerialDoEquipamentoNaoCFTV(String serialNumber){
        Utils.getElementByBy(wait, serialInputField).sendKeys(serialNumber);
        Utils.getElementByBy(wait, moveToFillEquipmentCredentialsButton).click();
    }
}
