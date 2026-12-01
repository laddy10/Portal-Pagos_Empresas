package tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import interactions.CapturarEvidencia;
import java.util.ArrayList;
import java.util.List;
import models.DatosPagoPse;
import models.DatosPagoTarjeta;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import userinterfaces.PaginaFormularioPagoTarjeta;
import utils.NormalizadorTexto;

public class DiligenciarFormularioPagoTarjeta implements Task {

  private static final int TIEMPO_ESPERA_SEGUNDOS = 15;

  private final DatosPagoPse datosCliente;
  private final DatosPagoTarjeta datosTarjeta;

  public DiligenciarFormularioPagoTarjeta(
      DatosPagoPse datosCliente, DatosPagoTarjeta datosTarjeta) {
    this.datosCliente = datosCliente;
    this.datosTarjeta = datosTarjeta;
  }

  public static DiligenciarFormularioPagoTarjeta conDatos(
      DatosPagoPse datosCliente, DatosPagoTarjeta datosTarjeta) {
    return Tasks.instrumented(DiligenciarFormularioPagoTarjeta.class, datosCliente, datosTarjeta);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    ingresarSinLog(
        actor, PaginaFormularioPagoTarjeta.CAMPO_NUMERO_TARJETA, datosTarjeta.getNumeroTarjeta());

    seleccionarOpcion(
        actor,
        PaginaFormularioPagoTarjeta.SELECT_MES_VENCIMIENTO,
        datosTarjeta.getMesVencimiento());
    seleccionarOpcion(
        actor,
        PaginaFormularioPagoTarjeta.SELECT_ANIO_VENCIMIENTO,
        datosTarjeta.getAnioVencimiento());

    ingresarSinLog(
        actor,
        PaginaFormularioPagoTarjeta.CAMPO_CODIGO_SEGURIDAD,
        datosTarjeta.getCodigoSeguridad());

    seleccionarOpcion(actor, PaginaFormularioPagoTarjeta.SELECT_CUOTAS, datosTarjeta.getCuotas());
    diligenciarCampo(
        actor, PaginaFormularioPagoTarjeta.CAMPO_NOMBRE_TARJETA, datosCliente.getTitular());
    seleccionarOpcion(
        actor,
        PaginaFormularioPagoTarjeta.SELECT_TIPO_DOCUMENTO,
        datosCliente.getTipoDocumento());
    diligenciarCampo(
        actor,
        PaginaFormularioPagoTarjeta.CAMPO_NUMERO_DOCUMENTO,
        datosCliente.getNumeroDocumento());
    diligenciarCampo(
        actor, PaginaFormularioPagoTarjeta.CAMPO_TELEFONO, datosCliente.getNumeroTelefono());
    diligenciarCampo(
        actor, PaginaFormularioPagoTarjeta.CAMPO_EMAIL, datosCliente.getCorreoElectronico());

    actor.attemptsTo(
        Scroll.to(PaginaFormularioPagoTarjeta.CAMPO_NUMERO_TARJETA),
        CapturarEvidencia.titulada("Formulario de tarjeta diligenciado - Datos de tarjeta"),
        Scroll.to(PaginaFormularioPagoTarjeta.CAMPO_EMAIL),
        CapturarEvidencia.titulada("Formulario de tarjeta diligenciado - Datos del titular"));
  }

  private static void ingresarSinLog(Actor actor, Target campo, String valor) {
    actor.attemptsTo(
        WaitUntil.the(campo, isVisible()).forNoMoreThan(TIEMPO_ESPERA_SEGUNDOS).seconds(),
        Scroll.to(campo));
    WebElement elemento = campo.resolveFor(actor);
    elemento.clear();
    elemento.sendKeys(valor);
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
      String textoNorm = NormalizadorTexto.normalizar(opcion.getText());
      String valorAtributo = NormalizadorTexto.normalizar(opcion.getAttribute("value"));
      if (textoNorm.equals(objetivoNorm) || valorAtributo.equals(objetivoNorm)) {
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
