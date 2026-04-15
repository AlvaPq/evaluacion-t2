package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import edu.pe.cibertec.screenplay.ui.CarritoPage;

public class ContadorDelCarrito implements Question<String> {

    public static ContadorDelCarrito valor() {
        return new ContadorDelCarrito();
    }

    @Override
    public String answeredBy(Actor actor) {

        actor.attemptsTo(
                WaitUntil.the(CarritoPage.CART_TOTAL, isVisible())
                        .forNoMoreThan(10).seconds()
        );

        return Text.of(CarritoPage.CART_TOTAL)
                .answeredBy(actor);
    }
}