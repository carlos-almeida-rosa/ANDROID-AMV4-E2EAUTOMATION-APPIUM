package steps;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.After;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.AuthenticationPage;
import support.Utils;
import java.time.Duration;

public class LoginSteps extends Utils {

    static AppiumDriver driver;
    static WebDriverWait wait;
    AuthenticationPage authenticationPage;

    @Given("que o aplicativo está aberto")
    public void que_o_aplicativo_esta_aberto() throws Exception {
        String activity = "br.virtus.jfl.amiot.ui.splash.NewSplashActivity";
        driver = startDriver(activity);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        authenticationPage = new AuthenticationPage(driver, wait);
    }

    @When("o usuario digitar email e senha invalidos")
    public void o_usuario_digitar_email_e_senha_invalidos() {
        authenticationPage.preencherEmailESenhaInvalidos();
    }

    @When("o usuario digitar o usuário {string} e senha {string}")
    public void o_usuario_digitar_o_usuario_e_senha(String email, String senha) {
        authenticationPage.preencherEmailESenhaValidos(email, senha);
    }

    @When("clicar no botão Entrar")
    public void clicar_no_botao_Entrar() {
        authenticationPage.clicarParaAutenticar();
    }

    @Then("clicar no botão para habilitar biometria depois")
    public void clicar_no_botao_para_habilitar_biometria_depois() {
        authenticationPage.verificarSeLogouEClicarParaHabilitarBiometriaDepois();
    }

    @Then("deve ver a mensagem de Usuário não encontrado.")
    public void deve_ver_a_mensagem_de_usuario_nao_encontrado(){
        authenticationPage.verificarMensagemDeUsuarioNaoEncontrado();
    }

    @After
    public void afterScenario(){
        quitDriver(driver, wait);
    }
}
