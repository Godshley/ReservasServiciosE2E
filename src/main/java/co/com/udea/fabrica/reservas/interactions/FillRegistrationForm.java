package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.models.Account;
import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.EMAIL_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.LAST_NAME_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.NAME_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.PASSWORD_INPUT;
import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.PROVIDER_TYPE_SELECT;
import static co.com.udea.fabrica.reservas.userinterfaces.RegisterPage.ROLE_SELECT;

public class FillRegistrationForm implements Interaction {

    private static final String PROVIDER_ROLE = "Proveedor de Servicios";
    private static final String CLIENT_ROLE = "Cliente";

    private final Account account;
    private final String role;

    public FillRegistrationForm(Account account, String role) {
        this.account = account;
        this.role = role;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue(account.getName()).into(NAME_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(account.getLastName()).into(LAST_NAME_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(account.getEmail()).into(EMAIL_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(Enter.theValue(account.getPassword()).into(PASSWORD_INPUT));
        WaitLittleBitTime.waitLittleBitTime();
        actor.attemptsTo(SelectFromOptions.byVisibleText(role).from(ROLE_SELECT));
        WaitLittleBitTime.waitLittleBitTime();
        if (account.getProviderType() != null) {
            actor.attemptsTo(SelectFromOptions.byVisibleText(account.getProviderType()).from(PROVIDER_TYPE_SELECT));
            WaitLittleBitTime.waitLittleBitTime();
        }
    }

    public static FillRegistrationForm asProvider(Account account) {
        return Tasks.instrumented(FillRegistrationForm.class, account, PROVIDER_ROLE);
    }

    public static FillRegistrationForm asClient(Account account) {
        return Tasks.instrumented(FillRegistrationForm.class, account, CLIENT_ROLE);
    }
}
