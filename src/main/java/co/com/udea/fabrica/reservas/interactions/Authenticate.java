package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.Account;
import co.com.udea.fabrica.reservas.utils.MaximumWaitTime;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.udea.fabrica.reservas.userinterfaces.LoginPage.EMAIL_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.LoginPage.PASSWORD_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.LoginPage.SIGN_IN_BUTTON;
import static co.com.udea.fabrica.reservas.userinterfaces.NavigationBar.ACTIVE_USER_MENU;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class Authenticate implements Interaction {

    private final Account account;

    public Authenticate(Account account) {
        this.account = account;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(account.getEmail()).into(EMAIL_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(account.getPassword()).into(PASSWORD_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(
                Click.on(SIGN_IN_BUTTON),
                WaitUntil.the(ACTIVE_USER_MENU, isVisible()).forNoMoreThan(MaximumWaitTime.inSeconds()).seconds());
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static Authenticate withCredentials(Account account) {
        return Tasks.instrumented(Authenticate.class, account);
    }
}
