package com.peluditosfelices.tasks;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import java.util.HashMap;
import java.util.Map;
import com.peluditosfelices.models.Usuario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.rest.interactions.Post;

public class CrearUsuarioApi implements Task {
    private final Usuario usuario;
    public CrearUsuarioApi(Usuario usuario) { this.usuario = usuario; }
    public static CrearUsuarioApi conDatos(Usuario usuario) { return instrumented(CrearUsuarioApi.class, usuario); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        Map<String, Object> body = new HashMap<>();
        body.put("username", usuario.getNumeroIdentificacion());
        body.put("firstName", usuario.getNombre());
        body.put("email", usuario.getCorreo());
        body.put("password", "1234");
        actor.attemptsTo(Post.to("/user").with(req -> req.header("Content-Type","application/json").header("Accept","application/json").body(body)));
    }
}
