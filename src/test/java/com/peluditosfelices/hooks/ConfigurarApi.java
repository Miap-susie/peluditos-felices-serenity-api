package com.peluditosfelices.hooks;

import io.cucumber.java.Before;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

public class ConfigurarApi {
    private static String normalizar(String raw) {
        if (raw == null || raw.trim().isEmpty()) return "https://petstore.swagger.io/v2";
        String s = raw.trim().replace(" ", "");
        if (!s.startsWith("http://") && !s.startsWith("https://")) s = "https://" + s;
        if (s.endsWith("/")) s = s.substring(0, s.length()-1);
        return s;
    }
    @Before
    public void setUp() {
        String base = System.getProperty("restapi.baseurl", "https://petstore.swagger.io/v2");
        String baseUrl = normalizar(base);
        SerenityRest.useRelaxedHTTPSValidation();
        SerenityRest.enableLoggingOfRequestAndResponseIfValidationFails();
        OnStage.setTheStage(new OnlineCast());
        Actor ana = OnStage.theActorCalled("Ana");
        ana.whoCan(CallAnApi.at(baseUrl));
        System.out.println("[Serenity] Base URL: " + baseUrl);
    }
}
