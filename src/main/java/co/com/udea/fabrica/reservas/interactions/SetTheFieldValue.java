package co.com.udea.fabrica.reservas.interactions;

import co.com.udea.fabrica.reservas.utils.WaitLittleBitTime;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

/**
 * Sets the value of date and time fields. Chrome renders them in the language of the
 * operating system, so typing into them is not reliable; the script writes the ISO value
 * and fires the same events a person would trigger.
 */
public class SetTheFieldValue implements Interaction {

    private static final String SET_VALUE_SCRIPT = "arguments[0].value = arguments[1];"
            + "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));"
            + "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));";

    private final Target field;
    private final String value;

    public SetTheFieldValue(Target field, String value) {
        this.field = field;
        this.value = value;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebElement element = field.resolveFor(actor).getWrappedElement();
        JavascriptExecutor browser = (JavascriptExecutor) BrowseTheWeb.as(actor).getDriver();
        browser.executeScript(SET_VALUE_SCRIPT, element, value);
        WaitLittleBitTime.waitLittleBitTime();
    }

    public static SetTheFieldValue of(Target field, String value) {
        return Tasks.instrumented(SetTheFieldValue.class, field, value);
    }
}
