package co.com.udea.fabrica.reservas.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target EMAIL_INPUT = Target.the("email input")
            .located(By.id("login-email"));
    public static final Target PASSWORD_INPUT = Target.the("password input")
            .located(By.id("login-password"));
    public static final Target SIGN_IN_BUTTON = Target.the("sign in button")
            .located(By.xpath("//form[@id='login-form']//button[@type='submit']"));

    private LoginPage() {
    }
}
