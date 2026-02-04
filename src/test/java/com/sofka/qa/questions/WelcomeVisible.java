package com.sofka.qa.questions;

import com.sofka.qa.ui.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class WelcomeVisible implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return LoginPage.WELCOME_TITLE.resolveFor(actor).isVisible();
    }

    public static WelcomeVisible isDisplayed() {
        return new WelcomeVisible();
    }
}
