package steps;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.FillEquipmentDataPage;
import pages.HomePage;
import pages.SelectEquipmentPage;
import support.Utils;
import java.time.Duration;


public class EquipmentsNonCCTVCrudSteps extends Utils {

    static AppiumDriver driver;
    static WebDriverWait wait;
    HomePage homePage;
    SelectEquipmentPage selectEquipmentPage;
    FillEquipmentDataPage fillEquipmentDataPage;

    @Given("o usuário clicar em +")
    public void o_usuario_clicar_para_adicionar () throws Exception {
        String activity = "br.virtus.jfl.amiot.MainActivity";
        driver = startDriver(activity);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        homePage = new HomePage(driver, wait);
        homePage.acessarTelaDeCadastrarEquipamentoNaoCFTV();
    }

    @When("digitar o número de série {string} do equipamento e clicar em Avançar")
    public void digitar_o_numero_de_serie_do_equipamento_e_clicar_em_avancar (String serialNumber) {
        selectEquipmentPage = new SelectEquipmentPage(driver, wait);
        selectEquipmentPage.preencherSerialDoEquipamentoNaoCFTV(serialNumber);
    }

    @When("digitar o nome do local {string}, senha {string}, marcar para Salvar senha e clicar em Concluir")
    public void preencher_as_credenciais_da_central_e_clicar_em_concluir (String placeName, String equipmentPassword) {
        fillEquipmentDataPage = new FillEquipmentDataPage(driver, wait);
        fillEquipmentDataPage.preencherDadosDoEquipamentoNaoCFTV(placeName, equipmentPassword);
    }

    @Then("ele deve ver na tela de equipamentos")
    public void ele_deve_ver () {
        homePage.conectarNoEquipamentoNaoCFTV();
    }

    @After
    public void afterScenario(){
        quitDriver(driver, wait);
    }

}
