package co.com.udea.fabrica.reservas.tasks;

import co.com.udea.fabrica.reservas.interactions.OpenTheCategoryForm;
import co.com.udea.fabrica.reservas.interactions.SaveTheCategory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

public class CreateTheCategory implements Task {

    private final String categoryName;

    public CreateTheCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                OpenTheCategoryForm.fromTheServicesPage(),
                SaveTheCategory.named(categoryName));
    }

    public static CreateTheCategory named(String categoryName) {
        return Tasks.instrumented(CreateTheCategory.class, categoryName);
    }
}
