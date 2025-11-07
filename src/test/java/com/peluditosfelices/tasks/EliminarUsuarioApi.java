package com.peluditosfelices.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Delete;

public class EliminarUsuarioApi implements Task {
    private final String username;
    public EliminarUsuarioApi(String username) { this.username = username; }
    public static EliminarUsuarioApi conId(String username) { return instrumented(EliminarUsuarioApi.class, username); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Delete.from("/user/{username}").with(req -> req.pathParam("username", username).header("Accept","application/json")));
    }
}
