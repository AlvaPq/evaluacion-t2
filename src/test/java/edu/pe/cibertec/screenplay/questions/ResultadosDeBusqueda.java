package edu.pe.cibertec.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

import edu.pe.cibertec.screenplay.ui.BusquedaPage;

import java.util.Collections;
import java.util.List;

public class ResultadosDeBusqueda implements Question<Boolean> {

    private String producto;

    public ResultadosDeBusqueda(String producto) {
        this.producto = producto;
    }

    public static ResultadosDeBusqueda contiene(String producto) {
        return new ResultadosDeBusqueda(producto);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        List<String> resultados = Collections.singletonList(Text.of(BusquedaPage.PRODUCT_RESULTS)
                .answeredBy(actor));

        return resultados.stream().anyMatch(texto -> texto.contains(producto));
    }
}