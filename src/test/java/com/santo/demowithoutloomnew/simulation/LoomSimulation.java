package com.santo.demowithoutloomnew.simulation;

import io.gatling.javaapi.core.ScenarioBuilder;
import io.gatling.javaapi.core.Simulation;
import io.gatling.javaapi.http.HttpProtocolBuilder;

import static io.gatling.javaapi.core.CoreDsl.atOnceUsers;
import static io.gatling.javaapi.core.CoreDsl.scenario;
import static io.gatling.javaapi.http.HttpDsl.http;
import static io.gatling.javaapi.http.HttpDsl.status;

public class LoomSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
        .baseUrl("http://localhost:8181")
        .acceptHeader("application/json");

    // Scénario: 100 utilisateurs qui arrivent tous en même temps
    ScenarioBuilder scn = scenario("Test Charge Loom")
        .exec(http("blocking_request")
            .get("/api/blocking/100") // Délai de 100ms
            .check(status().is(200))
        );

    {
        setUp(
            scn.injectOpen(atOnceUsers(100))
        ).protocols(httpProtocol);
    }
}