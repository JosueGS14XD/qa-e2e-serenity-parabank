package com.sofka.qa.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenParabank implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://parabank.parasoft.com/parabank/index.htm")
        );
    }

    public static OpenParabank open() {
        return instrumented(OpenParabank.class);
    }
}
