package com.peluditosfelices.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import java.util.HashMap;
import java.util.Map;
import com.peluditosfelices.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Put;

public class ActualizarUsuarioApi implements Task {
    private final String usernameActual;
    private final Usuario usuarioNuevo;
    public ActualizarUsuarioApi(String usernameActual, Usuario usuarioNuevo) {
        this.usernameActual = usernameActual;
        this.usuarioNuevo = usuarioNuevo;
    }
    public static ActualizarUsuarioApi conDatos(String usernameActual, Usuario usuarioNuevo) {
        return instrumented(ActualizarUsuarioApi.class, usernameActual, usuarioNuevo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", usernameActual); // mantener igual
        body.put("firstName", usuarioNuevo.getNombre());
        body.put("email", usuarioNuevo.getCorreo());
        body.put("password", "1234");
        actor.attemptsTo(Put.to("/user/{username}").with(req -> req.pathParam("username", usernameActual).header("Content-Type","application/json").header("Accept","application/json").body(body)));
    }
}
