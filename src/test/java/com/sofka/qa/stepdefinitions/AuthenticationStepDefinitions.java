package com.sofka.qa.stepdefinitions;

import com.sofka.qa.questions.RegistrationSuccess;
import com.sofka.qa.questions.WelcomeVisible;
import com.sofka.qa.tasks.Login;
import com.sofka.qa.tasks.OpenParabank;
import com.sofka.qa.tasks.RegisterUser;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class AuthenticationStepDefinitions {

    @Before
    public void setUp() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que el usuario ingresa al portal de Parabank")
    public void queElUsuarioIngresaAlPortalDeParabank() {
        theActorCalled("Usuario").attemptsTo(OpenParabank.open());
    }

    @When("el usuario se registra con:")
    public void elUsuarioSeRegistraCon(DataTable dataTable) {
        Map<String, String> data = dataTable.asMap(String.class, String.class);
        theActorCalled("Usuario").attemptsTo(RegisterUser.withData(data));
    }

    @Then("el sistema muestra el mensaje de éxito de registro")
    public void elSistemaMuestraElMensajeDeExitoDeRegistro() {
        theActorCalled("Usuario").should(seeThat(RegistrationSuccess.isVisible()));
    }

    @Given("que el usuario ya está registrado en Parabank")
    public void queElUsuarioYaEstaRegistradoEnParabank() {
        theActorCalled("Usuario").attemptsTo(OpenParabank.open());
    }

    @When("el usuario inicia sesión con usuario {string} y clave {string}")
    public void elUsuarioIniciaSesionConUsuarioYClave(String username, String password) {
        theActorCalled("Usuario").attemptsTo(Login.with(username, password));
    }

    @Then("el sistema muestra la página de bienvenida")
    public void elSistemaMuestraLaPaginaDeBienvenida() {
        theActorCalled("Usuario").should(seeThat(WelcomeVisible.isDisplayed()));
    }
}
