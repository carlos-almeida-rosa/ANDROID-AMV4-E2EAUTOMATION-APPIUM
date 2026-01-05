package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

public class EquipmentHomePage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By tabEquipmentHome = AppiumBy.xpath("//android.widget.TextView[@text=\"Automatizador\"]");
    private By btnAbrirPortao = AppiumBy.id("br.virtus.jfl.amiot:id/bt_open_gate");
    private By btnFecharPortao = AppiumBy.id("br.virtus.jfl.amiot:id/bt_close_gate");

    public EquipmentHomePage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void acessarAbaHomeDoEquipamento() {
        Utils.getElementByBy(wait, tabEquipmentHome).click();
    }

    public void interagirComPortao(){
        if (Utils.isStringPresent(driver, "Abrir")) {
            abrirPortao();
        } else if(Utils.isStringPresent(driver, "Fechar")){
            fecharPortao();
        }
    }

    public void abrirPortao() {
        Utils.getElementByBy(wait, btnAbrirPortao).click();
    }

    public void fecharPortao() {
        Utils.getElementByBy(wait, btnFecharPortao).click();
    }

}
