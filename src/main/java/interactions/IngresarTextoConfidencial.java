package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.WebElement;

public class IngresarTextoConfidencial implements Interaction {

  private final Target campo;
  private final String variableEntorno;

  public IngresarTextoConfidencial(Target campo, String variableEntorno) {
    this.campo = campo;
    this.variableEntorno = variableEntorno;
  }

  public static IngresarTextoConfidencial desdeVariable(String variableEntorno, Target campo) {
    return Tasks.instrumented(IngresarTextoConfidencial.class, campo, variableEntorno);
  }

  @Override
  @Step("{0} ingresa la credencial confidencial en #campo")
  public <T extends Actor> void performAs(T actor) {
    String secreto = System.getenv(variableEntorno);
    if (secreto == null || secreto.trim().isEmpty()) {
      throw new IllegalStateException(
          "No está configurada la variable de entorno "
              + variableEntorno
              + ". Configúrela antes de ejecutar el escenario (nunca la guarde en el"
              + " repositorio).");
    }

    WebElement elemento = campo.resolveFor(actor);
    elemento.clear();
    elemento.sendKeys(secreto);
  }
}
