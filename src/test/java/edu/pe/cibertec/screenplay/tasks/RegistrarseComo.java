package edu.pe.cibertec.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;

import edu.pe.cibertec.screenplay.ui.RegistroPage;

public class RegistrarseComo implements Task {

    private final String nombre;
    private final String apellido;
    private final String email;
    private final String telefono;
    private final String password;

    public RegistrarseComo(String nombre, String apellido, String email, String telefono, String password) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telefono = telefono;
        this.password = password;
    }

    public static RegistrarseComo conDatos(String nombre, String apellido, String email, String telefono, String password) {
        return Tasks.instrumented(RegistrarseComo.class, nombre, apellido, email, telefono, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        String correoUnico = "test" + System.currentTimeMillis() + "@mail.com";

        actor.attemptsTo(
                Enter.theValue(nombre).into(RegistroPage.FIRST_NAME),
                Enter.theValue(apellido).into(RegistroPage.LAST_NAME),
                Enter.theValue(correoUnico).into(RegistroPage.EMAIL),
                Enter.theValue(telefono).into(RegistroPage.TELEPHONE),
                Enter.theValue(password).into(RegistroPage.PASSWORD),
                Enter.theValue(password).into(RegistroPage.CONFIRM_PASSWORD)
        );
    }
}