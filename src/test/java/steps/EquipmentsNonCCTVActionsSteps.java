package steps;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.EquipmentHomePage;
import pages.ManageUsersPage;
import pages.PGMsPage;
import support.DataGenerator;
import support.Utils;

import java.time.Duration;

public class EquipmentsNonCCTVActionsSteps extends Utils {

    static AppiumDriver driver;
    static WebDriverWait wait;
    PGMsPage pgmsPage;
    EquipmentHomePage equipmentHomePage;
    ManageUsersPage manageUsersPage;

    @Given("que o aplicativo está aberto conectado no equipamento")
    public void que_o_aplicativo_esta_aberto_conectado_na_central () throws Exception{
        String activity = "br.virtus.jfl.amiot.ui.main.MainActivity";
        driver = startDriver(activity);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        pgmsPage = new PGMsPage(driver, wait);
        pgmsPage.acessarAbaPGM();
        pgmsPage.ativarPGMs();
        equipmentHomePage = new EquipmentHomePage(driver, wait);
        equipmentHomePage.acessarAbaHomeDoEquipamento();
        equipmentHomePage.interagirComPortao();
    }

    @When("o usuario cria outro usuario na quinta posicao")
    public void o_usuario_cria_outro_usuario_na_quinta_posicao () throws Exception{
        manageUsersPage = new ManageUsersPage(driver, wait);
        manageUsersPage.acessarGerenciamentoUsuarios();
        manageUsersPage.selecionarQuintoUsuario();
        manageUsersPage.editarQuintoUsuario();
        manageUsersPage.preencherNomeDoQuintoUsuario(DataGenerator.getNomeCompleto());
        manageUsersPage.preencherApartamentoDoQuintoUsuario(DataGenerator.getNumeroApartamento());
        manageUsersPage.preencherTelefoneDoQuintoUsuario(DataGenerator.getTelefoneCelular());
        manageUsersPage.preencherSerialDoQuintoUsuario("511046360");
        manageUsersPage.capturarControleRemotoQuintoUsuario();
        manageUsersPage.swipeAteEncontrarSwitchPermissaoAdm();
        manageUsersPage.swipeAteEncontrarSwitchPermissaoAcessoAoApp();
        manageUsersPage.swipeAteEncontrarBotaoConcluir();
    }

    @Then("o usuario deleta outro usuario na quinta posicao e retorna para a tela home")
    public void o_usuario_deleta_outro_usuario_na_quinta_posicao_e_retorna_para_a_tela_home () {
        manageUsersPage.selecionarQuintoUsuario();
        manageUsersPage.deletarQuintoUsuario();
        for(int i = 0; i < 2; i++){
            manageUsersPage.retornarParaTelaAnterior();
        }
        manageUsersPage.desconectarDoEquipamento();
        manageUsersPage.verificarTelaInicial();
    }

    @After
    public void afterScenario(){
        quitDriver(driver, wait);
    }

}
