package com.sofka.qa.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target USERNAME =
            Target.the("Login username").located(By.name("username"));

    public static final Target PASSWORD =
            Target.the("Login password").located(By.name("password"));

    public static final Target LOGIN_BUTTON =
            Target.the("Login button").located(By.cssSelector("input[value='Log In']"));

    public static final Target WELCOME_TITLE =
            Target.the("Welcome title")
                    .located(By.xpath("//*[contains(text(),'Welcome')]"));
}
