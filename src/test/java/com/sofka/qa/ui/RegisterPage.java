package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegisterPage {

    public static final Target REGISTER_LINK =
            Target.the("Register link").located(By.linkText("Register"));

    public static final Target FIRST_NAME =
            Target.the("First name").located(By.id("customer.firstName"));

    public static final Target LAST_NAME =
            Target.the("Last name").located(By.id("customer.lastName"));

    public static final Target ADDRESS =
            Target.the("Address").located(By.id("customer.address.street"));

    public static final Target CITY =
            Target.the("City").located(By.id("customer.address.city"));

    public static final Target STATE =
            Target.the("State").located(By.id("customer.address.state"));

    public static final Target ZIP_CODE =
            Target.the("Zip code").located(By.id("customer.address.zipCode"));

    public static final Target PHONE =
            Target.the("Phone").located(By.id("customer.phoneNumber"));

    public static final Target SSN =
            Target.the("SSN").located(By.id("customer.ssn"));

    public static final Target USERNAME =
            Target.the("Username").located(By.id("customer.username"));

    public static final Target PASSWORD =
            Target.the("Password").located(By.id("customer.password"));

    public static final Target CONFIRM_PASSWORD =
            Target.the("Confirm password").located(By.id("repeatedPassword"));

    public static final Target REGISTER_BUTTON =
            Target.the("Register button").located(By.cssSelector("input[value='Register']"));

    public static final Target SUCCESS_MESSAGE =
            Target.the("Registration success message")
                    .located(By.xpath("//*[contains(text(),'Your account was created successfully')]"));
}
