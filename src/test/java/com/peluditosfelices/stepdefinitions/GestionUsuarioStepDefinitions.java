package com.peluditosfelices.stepdefinitions;

import static org.awaitility.Awaitility.await;
import java.time.Duration;
import org.assertj.core.api.Assertions;
import com.peluditosfelices.models.Usuario;
import com.peluditosfelices.questions.CodigoRespuesta;
import com.peluditosfelices.tasks.ActualizarUsuarioApi;
import com.peluditosfelices.tasks.ConsultarUsuarioApi;
import com.peluditosfelices.tasks.CrearUsuarioApi;
import com.peluditosfelices.tasks.EliminarUsuarioApi;
import com.peluditosfelices.tasks.LoginUsuarioApi;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;

public class GestionUsuarioStepDefinitions {

    @Before
    public void prepararActor() {
        OnStage.theActorCalled("Ana");
    }

    private Actor ana() {
        return OnStage.theActorInTheSpotlight();
    }

    @Dado("que la API de Petstore esta configurada")
    public void apiConfigurada() {
        Assertions.assertThat(ana()).isNotNull();
    }

    @Cuando("creo un usuario con numero de identificacion {string}, nombre {string} y correo {string}")
    public void creoUsuario(String numeroId, String nombre, String correo) {
        ana().attemptsTo(CrearUsuarioApi.conDatos(new Usuario(numeroId, nombre, correo)));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("consulto el usuario por su numero de identificacion {string}")
    public void consultoUsuario(String numeroId) {
        // Espera hasta 4s, encuestando cada 500ms, a que el GET devuelva 200
        await().atMost(Duration.ofSeconds(4)).pollInterval(Duration.ofMillis(500))
                .pollInSameThread() // <--- AÑADIR ESTO
                .untilAsserted(() -> {
                    ana().attemptsTo(ConsultarUsuarioApi.conUsuario(numeroId));
                    Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
                });
    }

    @Y("actualizo el usuario {string} a numero de identificacion {string}, nombre {string} y correo {string}")
    public void actualizoUsuario(String actual, String nuevoId, String nuevoNombre,
            String nuevoCorreo) {
        ana().attemptsTo(ActualizarUsuarioApi.conDatos(actual,
                new Usuario(nuevoId, nuevoNombre, nuevoCorreo)));
        Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
    }

    @Y("inicio sesion con el usuario {string}")
    public void loginUsuario(String username) {
        // Espera hasta 3s, encuestando cada 400ms, a que el login devuelva 200
        await().atMost(Duration.ofSeconds(3)).pollInterval(Duration.ofMillis(400))
                .pollInSameThread() // <--- AÑADIR ESTO
                .untilAsserted(() -> {
                    ana().attemptsTo(LoginUsuarioApi.conCredenciales(username, "1234"));
                    Assertions.assertThat(SerenityRest.lastResponse().statusCode()).isEqualTo(200);
                });
    }

    @Y("elimino el usuario {string}")
    public void eliminoUsuario(String username) {
        // Acepta 200 o 404 (idempotente) y reintenta hasta 3s
        await().atMost(Duration.ofSeconds(3)).pollInterval(Duration.ofMillis(400))
                .pollInSameThread() // <--- AÑADIR ESTO
                .untilAsserted(() -> {
                    ana().attemptsTo(EliminarUsuarioApi.conId(username));
                    int code = SerenityRest.lastResponse().statusCode();
                    Assertions.assertThat(code).isIn(200, 404);
                });
    }

    @Entonces("el codigo de respuesta debe ser {int}")
    public void codigoDebeSer(int esperado) {
        Assertions.assertThat(CodigoRespuesta.obtenido().answeredBy(ana())).isEqualTo(esperado);
    }
}
