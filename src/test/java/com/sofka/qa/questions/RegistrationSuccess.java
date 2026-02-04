package com.sofka.qa.questions;

import com.sofka.qa.ui.RegisterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class RegistrationSuccess implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return RegisterPage.SUCCESS_MESSAGE.resolveFor(actor).isVisible();
    }

    public static RegistrationSuccess isVisible() {
        return new RegistrationSuccess();
    }
}
