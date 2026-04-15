package edu.pe.cibertec.screenplay.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.waits.WaitUntil;

import org.openqa.selenium.WebDriver;

import static org.junit.Assert.assertTrue;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import edu.pe.cibertec.screenplay.tasks.AgregarAlCarrito;
import edu.pe.cibertec.screenplay.questions.ContadorDelCarrito;
import edu.pe.cibertec.screenplay.ui.CarritoPage;
import net.serenitybdd.screenplay.questions.Text;

public class CarritoStepDefinitions {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor usuario = Actor.named("Usuario");

    @Before
    public void setUp() {
        usuario.can(BrowseTheWeb.with(driver));
    }




    @When("the user adds the product {string} to the cart")
    public void agregarProducto(String producto) {
        usuario.attemptsTo(
                AgregarAlCarrito.conNombre(producto)
        );
    }

    @Then("the cart should show {string}")
    public void validarContador(String esperado) {
        String texto = ContadorDelCarrito.valor().answeredBy(usuario);
        assertTrue(texto.contains(esperado));
    }

    @And("navigates to the cart")
    public void irAlCarrito() {
        usuario.attemptsTo(
                WaitUntil.the(CarritoPage.CART_TOTAL, isClickable())
                        .forNoMoreThan(10).seconds(),
                Click.on(CarritoPage.CART_TOTAL),

                WaitUntil.the(CarritoPage.VIEW_CART_BUTTON, isClickable())
                        .forNoMoreThan(10).seconds(),
                Click.on(CarritoPage.VIEW_CART_BUTTON)
        );
    }

    @Then("the user should see the product {string} in the cart list")
    public void validarProductoEnCarrito(String producto) {

        String nombre = Text.of(CarritoPage.PRODUCT_NAME_CART)
                .answeredBy(usuario);

        assertTrue(nombre.contains(producto));
    }
}