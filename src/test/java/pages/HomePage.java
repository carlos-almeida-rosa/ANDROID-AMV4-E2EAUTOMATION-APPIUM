package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

public class HomePage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By registerEquipmentButton = AppiumBy.id("br.virtus.jfl.amiot:id/btnFloatingActionAddDvr");
    private By equipmentCard = AppiumBy.id("br.virtus.jfl.amiot:id/btConnect");

    public HomePage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void acessarTelaDeCadastrarEquipamentoNaoCFTV(){
        Utils.getElementByBy(wait, registerEquipmentButton).click();
    }

    public void conectarNoEquipamentoNaoCFTV(){
        Utils.getElementByBy(wait, equipmentCard).click();
    }

}
