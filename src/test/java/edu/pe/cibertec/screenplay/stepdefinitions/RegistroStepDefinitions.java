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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import edu.pe.cibertec.screenplay.tasks.RegistrarseComo;
import edu.pe.cibertec.screenplay.ui.RegistroPage;

public class RegistroStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor usuario = Actor.named("Usuario");

    @Before
    public void setUp() {
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("the user navigates to the register page")
    public void abrirRegistro() {
        usuario.wasAbleTo(Open.url("https://naveenautomationlabs.com/opencart/index.php?route=account/register"));
    }

    @When("the user fills the form with first name {string}, last name {string}, email {string}, phone {string} and password {string}")
    public void llenarFormulario(String nombre, String apellido, String email, String telefono, String password) {
        usuario.attemptsTo(
                RegistrarseComo.conDatos(nombre, apellido, email, telefono, password)
        );
    }

    @And("accepts the privacy policy")
    public void aceptarPolitica() {
        usuario.attemptsTo(
                Click.on(RegistroPage.PRIVACY_POLICY)
        );
    }

    @And("clicks on continue")
    public void continuar() {
        usuario.attemptsTo(
                Click.on(RegistroPage.CONTINUE_BUTTON)
        );
    }

    @Then("the user should see the message {string}")
    public void validarMensaje(String mensajeEsperado) {
        String mensaje = Text.of(RegistroPage.SUCCESS_MESSAGE).answeredBy(usuario);
        assertTrue(mensaje.contains(mensajeEsperado));
    }
}