package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.NormalizadorTexto;

public class PagaEnLineaCargo implements Question<Boolean> {

  public static PagaEnLineaCargo correctamente() {
    return new PagaEnLineaCargo();
  }

  @Override
  public Boolean answeredBy(Actor actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();
    String urlActual = driver.getCurrentUrl();
    String textoPagina =
        NormalizadorTexto.normalizar(driver.findElement(By.tagName("body")).getText());

    boolean urlConfirmacion =
        urlActual != null && urlActual.toLowerCase().contains("confirmacion.php");
    boolean contienePagaEnLinea =
        textoPagina.contains(NormalizadorTexto.normalizar("Paga en línea"));

    return urlConfirmacion && contienePagaEnLinea;
  }
}
