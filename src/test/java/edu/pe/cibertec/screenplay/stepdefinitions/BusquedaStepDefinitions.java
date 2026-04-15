package edu.pe.cibertec.screenplay.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;

import edu.pe.cibertec.screenplay.tasks.BuscarProducto;
import edu.pe.cibertec.screenplay.questions.ResultadosDeBusqueda;
import edu.pe.cibertec.screenplay.ui.BusquedaPage;
import net.serenitybdd.screenplay.questions.Text;

public class BusquedaStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor usuario = Actor.named("Usuario");

    @Before
    public void setUp() {
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("the user is on the OpenCart home page")
    public void abrirHome() {
        usuario.wasAbleTo(
                Open.url("https://naveenautomationlabs.com/opencart/")
        );
    }

    @When("the user searches for the product {string}")
    public void buscarProducto(String producto) {
        usuario.attemptsTo(
                BuscarProducto.conNombre(producto)
        );
    }

    @Then("the user should see at least one result with the name {string}")
    public void validarResultados(String producto) {
        assertTrue(
                ResultadosDeBusqueda.contiene(producto)
                        .answeredBy(usuario)
        );
    }

    @Then("the user should see the search message {string}")
    public void validarMensajeBusqueda(String mensajeEsperado) {
        String mensaje = Text.of(BusquedaPage.NO_RESULTS_MESSAGE)
                .answeredBy(usuario);

        assertTrue(mensaje.contains(mensajeEsperado));
    }
}