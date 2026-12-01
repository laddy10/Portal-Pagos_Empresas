package questions;

import interactions.CapturarEvidencia;
import java.util.List;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import userinterfaces.PaginaBotonBancolombia;
import utils.NormalizadorTexto;

public class BotonBancolombiaCargo implements Question<Boolean> {

  public static final String MENSAJE_BLOQUEO_IMPERVA =
      "Direccionamiento a Bancolombia realizado, pero el acceso fue bloqueado por Imperva"
          + " (Error 15).";

  private static final By IFRAME_IMPERVA = By.cssSelector("iframe[src*='_Incapsula_Resource']");

  public static BotonBancolombiaCargo correctamente() {
    return new BotonBancolombiaCargo();
  }

  @Override
  public Boolean answeredBy(Actor actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();

    if (esBloqueoImpervaError15(driver)) {
      actor.attemptsTo(
          CapturarEvidencia.titulada(
              "Bloqueo externo Imperva Access Denied Error 15 en Botón Bancolombia"));
      throw new AssertionError(MENSAJE_BLOQUEO_IMPERVA);
    }

    String urlActual = driver.getCurrentUrl();
    boolean urlBancolombia =
        urlActual != null && urlActual.toLowerCase().contains("bancolombia");
    boolean bienvenidaVisible =
        PaginaBotonBancolombia.MENSAJE_BIENVENIDA.resolveFor(actor).isVisible();
    boolean usuarioVisible =
        PaginaBotonBancolombia.CAMPO_USUARIO.resolveFor(actor).isVisible();

    return urlBancolombia && bienvenidaVisible && usuarioVisible;
  }

  public static boolean esBloqueoImpervaError15(WebDriver driver) {
    try {
      List<WebElement> iframesImperva = driver.findElements(IFRAME_IMPERVA);
      for (WebElement iframe : iframesImperva) {
        String src = iframe.getAttribute("src");
        if (src != null && src.toLowerCase().contains("edet=15")) {
          return true;
        }
      }

      String titulo = NormalizadorTexto.normalizar(driver.getTitle());
      String cuerpo =
          NormalizadorTexto.normalizar(driver.findElement(By.tagName("body")).getText());
      String contenido = titulo + " " + cuerpo;

      boolean mencionaError15 = contenido.contains("error 15");
      boolean mencionaBloqueo =
          contenido.contains("access denied")
              || contenido.contains("acceso denegado")
              || contenido.contains("imperva")
              || contenido.contains("incapsula");

      return mencionaError15 && mencionaBloqueo;
    } catch (Exception ignorado) {
      return false;
    }
  }
}
