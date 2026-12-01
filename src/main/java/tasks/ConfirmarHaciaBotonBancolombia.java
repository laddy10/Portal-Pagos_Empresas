package tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import interactions.CapturarEvidencia;
import java.util.List;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import questions.BotonBancolombiaCargo;
import userinterfaces.PaginaPortalPagosEmpresas;

public class ConfirmarHaciaBotonBancolombia implements Task {

  private static final int TIEMPO_ESPERA_SEGUNDOS = 25;

  public static ConfirmarHaciaBotonBancolombia ahora() {
    return Tasks.instrumented(ConfirmarHaciaBotonBancolombia.class);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();

    actor.attemptsTo(
        WaitUntil.the(PaginaPortalPagosEmpresas.BOTON_CONFIRMAR_MEDIO_PAGO, isVisible())
            .forNoMoreThan(TIEMPO_ESPERA_SEGUNDOS)
            .seconds(),
        Scroll.to(PaginaPortalPagosEmpresas.BOTON_CONFIRMAR_MEDIO_PAGO),
        WaitUntil.the(PaginaPortalPagosEmpresas.BOTON_CONFIRMAR_MEDIO_PAGO, isClickable())
            .forNoMoreThan(TIEMPO_ESPERA_SEGUNDOS)
            .seconds(),
        Click.on(PaginaPortalPagosEmpresas.BOTON_CONFIRMAR_MEDIO_PAGO));

    ResultadoRedireccion resultado = esperarDestinoOBloqueoImperva(driver);

    if (resultado == ResultadoRedireccion.BLOQUEO_IMPERVA_ERROR_15) {
      actor.attemptsTo(
          CapturarEvidencia.titulada(
              "Bloqueo externo Imperva Access Denied Error 15 en Botón Bancolombia"));
      System.out.println("BLOQUEO_EXTERNO_IMPERVA=ERROR_15");
      throw new AssertionError(BotonBancolombiaCargo.MENSAJE_BLOQUEO_IMPERVA);
    }

    actor.attemptsTo(
        CapturarEvidencia.titulada("Direccionamiento al portal Botón Bancolombia"));
  }

  private static ResultadoRedireccion esperarDestinoOBloqueoImperva(WebDriver driver) {
    By locatorUsuario =
        By.xpath(
            "//input[@id='username' or @name='username' or @id='usuario' or @name='usuario'"
                + " or @type='text' or @type='email']");

    return new WebDriverWait(driver, TIEMPO_ESPERA_SEGUNDOS)
        .until(
            navegador -> {
              if (BotonBancolombiaCargo.esBloqueoImpervaError15(navegador)) {
                return ResultadoRedireccion.BLOQUEO_IMPERVA_ERROR_15;
              }
              String urlActual = navegador.getCurrentUrl();
              if (urlActual != null
                  && urlActual.toLowerCase().contains("bancolombia")
                  && esVisible(navegador, locatorUsuario)) {
                return ResultadoRedireccion.BANCOLOMBIA_CARGO;
              }
              return null;
            });
  }

  private static boolean esVisible(WebDriver driver, By locator) {
    List<WebElement> elementos = driver.findElements(locator);
    for (WebElement elemento : elementos) {
      try {
        if (elemento.isDisplayed()) {
          return true;
        }
      } catch (Exception ignorado) {
        // Ignorar elementos obsoletos durante redirecciones
      }
    }
    return false;
  }

  private enum ResultadoRedireccion {
    BANCOLOMBIA_CARGO,
    BLOQUEO_IMPERVA_ERROR_15
  }
}
