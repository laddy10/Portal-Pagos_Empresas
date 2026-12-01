package interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IngresarClaveAccesoPruebas implements Interaction {

  public static final String VARIABLE_CLAVE_PORTAL = "PORTAL_PAGOS_PASSWORD";
  private static final int TIEMPO_ESPERA_SEGUNDOS = 10;

  public IngresarClaveAccesoPruebas() {}

  public static IngresarClaveAccesoPruebas desdeEntorno() {
    return Tasks.instrumented(IngresarClaveAccesoPruebas.class);
  }

  @Override
  @Step("{0} ingresa la clave de acceso del ambiente de pruebas")
  public <T extends Actor> void performAs(T actor) {
    String clave = System.getenv(VARIABLE_CLAVE_PORTAL);
    if (clave == null || clave.trim().isEmpty()) {
      throw new IllegalStateException(
          "No está configurada la variable "
              + VARIABLE_CLAVE_PORTAL
              + ". Si la acaba de configurar, cierre y vuelva a abrir el IDE (y ejecute"
              + " 'gradlew --stop'): los programas abiertos antes no ven variables nuevas.");
    }

    WebDriver driver = BrowseTheWeb.as(actor).getDriver();
    WebDriverWait wait = new WebDriverWait(driver, TIEMPO_ESPERA_SEGUNDOS);
    Alert prompt;
    try {
      prompt = wait.until(ExpectedConditions.alertIsPresent());
    } catch (TimeoutException exception) {
      // Con perfil persistente el portal puede no volver a pedir la clave.
      System.out.println("CLAVE_ACCESO_PRUEBAS=NO_SOLICITADA");
      return;
    }

    prompt.sendKeys(clave);
    prompt.accept();
  }
}
