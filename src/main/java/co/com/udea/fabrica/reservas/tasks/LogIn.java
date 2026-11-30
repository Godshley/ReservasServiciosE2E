package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.Authenticate;
import co.com.udea.fabrica.reservas.interactions.GoToTheLoginForm;
import co.com.udea.fabrica.reservas.models.Account;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class LogIn implements Task {

    private final Account account;

    public LogIn(Account account) {
        this.account = account;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                GoToTheLoginForm.fromTheGuestMenu(),
                Authenticate.withCredentials(account));
    }

    public static LogIn withTheAccount(Account account) {
        return Tasks.instrumented(LogIn.class, account);
    }
}
