package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import support.Utils;

public class ManageUsersPage {

    private AppiumDriver driver;
    private WebDriverWait wait;
    private By btnManageUsers = AppiumBy.id("br.virtus.jfl.amiot:id/action_manage_users");
    private By user5 = AppiumBy.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[5]/android.view.View/android.widget.Button");
    private By editUser5 = AppiumBy.xpath("//android.widget.TextView[@text=\"Editar\"]");
    private By userName = AppiumBy.xpath("//android.widget.ScrollView/android.view.View[1]/androidx.compose.ui.viewinterop.ViewFactoryHolder/android.widget.EditText");
    private By userApartment = AppiumBy.xpath("//android.widget.ScrollView/android.view.View[2]/androidx.compose.ui.viewinterop.ViewFactoryHolder/android.widget.EditText");
    private By userPhoneNumber = AppiumBy.xpath("//android.widget.ScrollView/android.view.View[3]/androidx.compose.ui.viewinterop.ViewFactoryHolder/android.widget.EditText");
    private By userSerialNumber = AppiumBy.xpath("//android.widget.ScrollView/android.view.View[4]/androidx.compose.ui.viewinterop.ViewFactoryHolder/android.widget.EditText");
    private By captureControlUser = AppiumBy.xpath("//android.widget.TextView[@text=\"Capturar controle\"]");
    private By deleteUser5 = AppiumBy.xpath("//android.widget.TextView[@text=\"Apagar\"]");
    private By confirmDeleteUser5 = AppiumBy.id("android:id/button1");
    private By retornarParaTelaAnterior = AppiumBy.xpath("//android.widget.ImageButton[@content-desc=\"Navegar para cima\"]");
    private By disconnectEquipment = AppiumBy.id("br.virtus.jfl.amiot:id/btDisconnect");


    public ManageUsersPage(AppiumDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void acessarGerenciamentoUsuarios() {
        Utils.getElementByBy(wait, btnManageUsers).click();
    }

    public void selecionarQuintoUsuario() {
        Utils.getElementByBy(wait, user5).click();
    }

    public void editarQuintoUsuario() {
        Utils.getElementByBy(wait, editUser5).click();
    }

    public void preencherNomeDoQuintoUsuario(String nomeUsuario) {
        Utils.getElementByBy(wait, userName).sendKeys(nomeUsuario);
    }

    public void preencherApartamentoDoQuintoUsuario(String apartamento) {
        Utils.getElementByBy(wait, userApartment).sendKeys(apartamento);
    }

    public void preencherTelefoneDoQuintoUsuario(String telefone) {
        Utils.getElementByBy(wait, userPhoneNumber).sendKeys(telefone);
    }

    public void preencherSerialDoQuintoUsuario(String serial) {
        Utils.getElementByBy(wait, userSerialNumber).sendKeys(serial);
    }

    public void capturarControleRemotoQuintoUsuario() {
        Utils.getElementByBy(wait, captureControlUser).click();
    }

    public void swipeAteEncontrarSwitchPermissaoAdm() {
        Utils.scrollAndClickByIndex(driver, "android.widget.Switch", 4);
    }

    public void swipeAteEncontrarSwitchPermissaoAcessoAoApp() {
        Utils.scrollAndClickByIndex(driver, "android.widget.Switch", 5);
    }

    public void swipeAteEncontrarBotaoConcluir() {
        Utils.scrollAndClickByText(driver, "Concluir");
    }

    public void deletarQuintoUsuario() {
        Utils.getElementByBy(wait, deleteUser5).click();
        Utils.getElementByBy(wait, confirmDeleteUser5).click();
    }

    public void retornarParaTelaAnterior() {
        Utils.getElementByBy(wait, retornarParaTelaAnterior).click();
    }

    public void desconectarDoEquipamento() {
        Utils.getElementByBy(wait, disconnectEquipment).click();
    }

    public void verificarTelaInicial() {
        Utils.getElementByxPath(wait, "//android.widget.ImageButton[@resource-id=\"br.virtus.jfl.amiot:id/btnFloatingActionAddDvr\"]");
    }

}
