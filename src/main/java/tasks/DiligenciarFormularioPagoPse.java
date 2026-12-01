package tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import interactions.CapturarEvidencia;
import java.util.ArrayList;
import java.util.List;
import models.DatosPagoPse;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import userinterfaces.PaginaFormularioPagoPse;
import utils.NormalizadorTexto;

public class DiligenciarFormularioPagoPse implements Task {

  private static final int TIEMPO_ESPERA_SEGUNDOS = 15;

  private final DatosPagoPse datos;

  public DiligenciarFormularioPagoPse(DatosPagoPse datos) {
    this.datos = datos;
  }

  public static DiligenciarFormularioPagoPse conDatos(DatosPagoPse datos) {
    return Tasks.instrumented(DiligenciarFormularioPagoPse.class, datos);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    seleccionarOpcion(actor, PaginaFormularioPagoPse.SELECT_BANCO, datos.getBanco());
    diligenciarCampo(actor, PaginaFormularioPagoPse.CAMPO_NOMBRE_TITULAR, datos.getTitular());
    seleccionarOpcion(actor, PaginaFormularioPagoPse.SELECT_TIPO_CLIENTE, datos.getTipoCliente());
    seleccionarOpcion(
        actor, PaginaFormularioPagoPse.SELECT_TIPO_DOCUMENTO, datos.getTipoDocumento());
    diligenciarCampo(
        actor, PaginaFormularioPagoPse.CAMPO_NUMERO_DOCUMENTO, datos.getNumeroDocumento());
    diligenciarCampo(
        actor, PaginaFormularioPagoPse.CAMPO_NUMERO_TELEFONO, datos.getNumeroTelefono());
    diligenciarCampo(
        actor, PaginaFormularioPagoPse.CAMPO_CORREO_ELECTRONICO, datos.getCorreoElectronico());

    actor.attemptsTo(
        Scroll.to(PaginaFormularioPagoPse.SELECT_BANCO),
        CapturarEvidencia.titulada("Formulario de pago PSE diligenciado"),
        Scroll.to(PaginaFormularioPagoPse.CAMPO_CORREO_ELECTRONICO));
  }

  private static void diligenciarCampo(Actor actor, Target campo, String valor) {
    actor.attemptsTo(
        WaitUntil.the(campo, isVisible()).forNoMoreThan(TIEMPO_ESPERA_SEGUNDOS).seconds(),
        Scroll.to(campo),
        Enter.theValue(valor).into(campo));
  }

  private static void seleccionarOpcion(Actor actor, Target selectorTarget, String valorEsperado) {
    actor.attemptsTo(
        WaitUntil.the(selectorTarget, isVisible()).forNoMoreThan(TIEMPO_ESPERA_SEGUNDOS).seconds(),
        Scroll.to(selectorTarget));

    Select select = new Select(selectorTarget.resolveFor(actor));
    String objetivoNorm = NormalizadorTexto.normalizar(valorEsperado);

    for (WebElement opcion : select.getOptions()) {
      if (NormalizadorTexto.normalizar(opcion.getText()).equals(objetivoNorm)) {
        select.selectByVisibleText(opcion.getText());
        return;
      }
    }

    List<String> disponibles = new ArrayList<>();
    for (WebElement opcion : select.getOptions()) {
      String texto = opcion.getText();
      String textoNorm = NormalizadorTexto.normalizar(texto);
      if (!textoNorm.isEmpty()) {
        disponibles.add(texto.trim());
        if (textoNorm.contains(objetivoNorm) || objetivoNorm.contains(textoNorm)) {
          select.selectByVisibleText(texto);
          return;
        }
      }
    }

    throw new IllegalStateException(
        "No se encontró la opción '"
            + valorEsperado
            + "' en "
            + selectorTarget.getName()
            + ". Opciones disponibles: "
            + disponibles);
  }
}
