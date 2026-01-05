package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FillEquipmentDataPage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By placeNameField = AppiumBy.id("br.virtus.jfl.amiot:id/et_name");
    private By passwordEquipmentField = AppiumBy.id("br.virtus.jfl.amiot:id/et_password");
    private By savePasswordSwitch = AppiumBy.id("br.virtus.jfl.amiot:id/pgm_save_password");
    private By serialQC5001 = AppiumBy.id("br.virtus.jfl.amiot:id/tvSerial");

    public FillEquipmentDataPage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void preencherDadosDoEquipamentoNaoCFTV(String placeName, String equipmentPassword){
        Utils.getElementByBy(wait, placeNameField).sendKeys(placeName);
        Utils.getElementByBy(wait, passwordEquipmentField).sendKeys(equipmentPassword);
        Utils.getElementByBy(wait, savePasswordSwitch).click();
        swipeAteEncontrarBotaoConcluir();
        assertEquals("Serial: 1107270280", Utils.getElementByBy(wait, serialQC5001).getText());

    }

    public void swipeAteEncontrarBotaoConcluir() {
        Utils.scrollAndClickByText(driver, "Concluir");
    }

}
