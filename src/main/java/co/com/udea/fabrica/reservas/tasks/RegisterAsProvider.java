package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.FillRegistrationForm;
import co.com.udea.fabrica.reservas.interactions.GoToTheRegistrationForm;
import co.com.udea.fabrica.reservas.interactions.SubmitTheRegistration;
import co.com.udea.fabrica.reservas.models.Account;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class RegisterAsProvider implements Task {

    private final Account account;

    public RegisterAsProvider(Account account) {
        this.account = account;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                GoToTheRegistrationForm.fromTheGuestMenu(),
                FillRegistrationForm.asProvider(account),
                SubmitTheRegistration.form());
    }

    public static RegisterAsProvider withTheAccount(Account account) {
        return Tasks.instrumented(RegisterAsProvider.class, account);
    }
}
