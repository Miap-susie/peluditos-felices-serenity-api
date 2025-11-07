package com.peluditosfelices.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class ConsultarUsuarioApi implements Task {
    private final String username;
    public ConsultarUsuarioApi(String username) { this.username = username; }
    public static ConsultarUsuarioApi conUsuario(String username) { return instrumented(ConsultarUsuarioApi.class, username); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Get.resource("/user/{username}").with(req -> req.pathParam("username", username).header("Accept","application/json")));
    }
}
