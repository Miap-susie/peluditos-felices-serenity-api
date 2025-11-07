package com.peluditosfelices.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Get;

public class LoginUsuarioApi implements Task {
    private final String username;
    private final String password;
    public LoginUsuarioApi(String username, String password) { this.username = username; this.password = password; }
    public static LoginUsuarioApi conCredenciales(String username, String password) { return instrumented(LoginUsuarioApi.class, username, password); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Get.resource("/user/login").with(req -> req.queryParam("username", username).queryParam("password", password).header("Accept","application/json")));
    }
}
