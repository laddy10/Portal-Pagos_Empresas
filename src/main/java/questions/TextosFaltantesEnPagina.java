package questions;

import java.util.ArrayList;
import java.util.List;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.NormalizadorTexto;

public class TextosFaltantesEnPagina implements Question<List<String>> {

  private final List<String> textosEsperados;

  public TextosFaltantesEnPagina(List<String> textosEsperados) {
    this.textosEsperados = textosEsperados;
  }

  public static TextosFaltantesEnPagina para(List<String> textosEsperados) {
    return new TextosFaltantesEnPagina(textosEsperados);
  }

  @Override
  public List<String> answeredBy(Actor actor) {
    WebDriver driver = BrowseTheWeb.as(actor).getDriver();
    String textoPagina =
        NormalizadorTexto.normalizar(driver.findElement(By.tagName("body")).getText());

    List<String> faltantes = new ArrayList<>();
    for (String textoEsperado : textosEsperados) {
      if (!textoPagina.contains(NormalizadorTexto.normalizar(textoEsperado))) {
        faltantes.add(textoEsperado);
      }
    }
    return faltantes;
  }
}
