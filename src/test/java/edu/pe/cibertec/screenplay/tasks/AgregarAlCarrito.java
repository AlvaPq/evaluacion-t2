package edu.pe.cibertec.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

import edu.pe.cibertec.screenplay.ui.CarritoPage;

public class AgregarAlCarrito implements Task {

    private String producto;

    public AgregarAlCarrito(String producto) {
        this.producto = producto;
    }

    public static AgregarAlCarrito conNombre(String producto) {
        return Tasks.instrumented(AgregarAlCarrito.class, producto);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(producto).into(CarritoPage.SEARCH_INPUT),
                Click.on(CarritoPage.SEARCH_BUTTON),


                WaitUntil.the(CarritoPage.ADD_TO_CART_BUTTON(producto), isClickable())
                        .forNoMoreThan(10).seconds(),

                Click.on(CarritoPage.ADD_TO_CART_BUTTON(producto))
        );
    }
}