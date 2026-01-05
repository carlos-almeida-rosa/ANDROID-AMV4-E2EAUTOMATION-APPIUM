package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.DataGenerator;
import support.Utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthenticationPage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By emailInput = AppiumBy.id("br.virtus.jfl.amiot:id/etAccountEmail");
    private By passwordInput = AppiumBy.id("br.virtus.jfl.amiot:id/etAccountPassword");
    private By signInButton = AppiumBy.id("br.virtus.jfl.amiot:id/btAccountConfirm");
    private By enableBiometricsLaterButton = AppiumBy.id("br.virtus.jfl.amiot:id/btEnableBiometricsLater");
    private By wrongPasswordMessage = AppiumBy.id("br.virtus.jfl.amiot:id/tvMessage");
    private By userNotFoundDialogButton = AppiumBy.id("br.virtus.jfl.amiot:id/btPositive");

    public AuthenticationPage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void preencherEmailESenhaInvalidos(){
        Utils.getElementByBy(wait, emailInput).sendKeys(DataGenerator.getEmail());
        Utils.getElementByBy(wait, passwordInput).sendKeys(DataGenerator.getPassword());
    }

    public void preencherEmailESenhaValidos(String email, String senha){
        Utils.getElementByBy(wait, emailInput).sendKeys(email);
        Utils.getElementByBy(wait, passwordInput).sendKeys(senha);
    }

    public void clicarParaAutenticar(){
        Utils.getElementByBy(wait, signInButton).click();
    }

    public void verificarSeLogouEClicarParaHabilitarBiometriaDepois(){
        assertEquals("Habilitar mais tarde", Utils.getElementByBy(wait, enableBiometricsLaterButton).getText());
        Utils.getElementByBy(wait, enableBiometricsLaterButton).click();
    }

    public void verificarMensagemDeUsuarioNaoEncontrado(){
        assertEquals("Usuário não encontrado.", Utils.getElementByBy(wait, wrongPasswordMessage).getText());
        Utils.getElementByBy(wait, userNotFoundDialogButton).click();
    }

}
