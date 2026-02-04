package com.sofka.qa.tasks;

import com.sofka.qa.ui.RegisterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class RegisterUser implements Task {

    private final Map<String, String> data;

    public RegisterUser(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(RegisterPage.REGISTER_LINK),

                Enter.theValue(data.get("firstName")).into(RegisterPage.FIRST_NAME),
                Enter.theValue(data.get("lastName")).into(RegisterPage.LAST_NAME),
                Enter.theValue(data.get("address")).into(RegisterPage.ADDRESS),
                Enter.theValue(data.get("city")).into(RegisterPage.CITY),
                Enter.theValue(data.get("state")).into(RegisterPage.STATE),
                Enter.theValue(data.get("zipCode")).into(RegisterPage.ZIP_CODE),
                Enter.theValue(data.get("phone")).into(RegisterPage.PHONE),
                Enter.theValue(data.get("ssn")).into(RegisterPage.SSN),

                Enter.theValue(data.get("username")).into(RegisterPage.USERNAME),
                Enter.theValue(data.get("password")).into(RegisterPage.PASSWORD),
                Enter.theValue(data.get("password")).into(RegisterPage.CONFIRM_PASSWORD),

                Click.on(RegisterPage.REGISTER_BUTTON)
        );
    }

    public static RegisterUser withData(Map<String, String> data) {
        return instrumented(RegisterUser.class, data);
    }
}
