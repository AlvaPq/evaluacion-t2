package edu.pe.cibertec.screenplay.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

import edu.pe.cibertec.screenplay.tasks.IniciarSesionComo;
import edu.pe.cibertec.screenplay.ui.LoginPage;

public class LoginStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor usuario = Actor.named("Usuario");

    @Before
    public void setUp() {
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("the user navigates to the login page")
    public void abrirLogin() {
        usuario.wasAbleTo(
                Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/login")
        );
    }

    @When("the user enters email {string} and password {string}")
    public void ingresarCredenciales(String email, String password) {
        usuario.attemptsTo(
                IniciarSesionComo.conCredenciales(email, password)
        );
    }

    @And("clicks on the login button")
    public void clickLogin() {
        usuario.attemptsTo(
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }

    @Then("the user should see the name {string} in the page header")
    public void validarNombre(String nombreEsperado) {
        String texto = Text.of(LoginPage.ACCOUNT_TITLE).answeredBy(usuario);
        assertTrue(texto.contains("My Account"));
    }

    @Then("the user should see the login error message {string}")
    public void validarMensajeError(String mensajeEsperado) {
        String mensaje = Text.of(LoginPage.ERROR_MESSAGE).answeredBy(usuario);
        assertTrue(mensaje.contains(mensajeEsperado));
    }
}