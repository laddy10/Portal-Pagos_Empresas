package questions;

import models.DatosPagoPse;
import models.DatosPagoTarjeta;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import userinterfaces.PaginaFormularioPagoTarjeta;
import utils.NormalizadorTexto;

public class FormularioPagoTarjetaDiligenciado implements Question<Boolean> {

  private final DatosPagoPse datosCliente;
  private final DatosPagoTarjeta datosTarjeta;

  public FormularioPagoTarjetaDiligenciado(
      DatosPagoPse datosCliente, DatosPagoTarjeta datosTarjeta) {
    this.datosCliente = datosCliente;
    this.datosTarjeta = datosTarjeta;
  }

  public static FormularioPagoTarjetaDiligenciado conDatos(
      DatosPagoPse datosCliente, DatosPagoTarjeta datosTarjeta) {
    return new FormularioPagoTarjetaDiligenciado(datosCliente, datosTarjeta);
  }

  @Override
  public Boolean answeredBy(Actor actor) {
    boolean numeroTarjetaOk =
        coincideSoloDigitos(
            actor,
            PaginaFormularioPagoTarjeta.CAMPO_NUMERO_TARJETA,
            datosTarjeta.getNumeroTarjeta());
    boolean mesOk =
        coincideSelect(
            actor,
            PaginaFormularioPagoTarjeta.SELECT_MES_VENCIMIENTO,
            datosTarjeta.getMesVencimiento());
    boolean anioOk =
        coincideSelect(
            actor,
            PaginaFormularioPagoTarjeta.SELECT_ANIO_VENCIMIENTO,
            datosTarjeta.getAnioVencimiento());
    boolean cvvOk =
        coincideSoloDigitos(
            actor,
            PaginaFormularioPagoTarjeta.CAMPO_CODIGO_SEGURIDAD,
            datosTarjeta.getCodigoSeguridad());
    boolean cuotasOk =
        coincideSelect(
            actor, PaginaFormularioPagoTarjeta.SELECT_CUOTAS, datosTarjeta.getCuotas());
    boolean titularOk =
        coincideInput(
            actor, PaginaFormularioPagoTarjeta.CAMPO_NOMBRE_TARJETA, datosCliente.getTitular());
    boolean tipoDocOk =
        coincideSelect(
            actor,
            PaginaFormularioPagoTarjeta.SELECT_TIPO_DOCUMENTO,
            datosCliente.getTipoDocumento());
    boolean numeroDocOk =
        coincideInput(
            actor,
            PaginaFormularioPagoTarjeta.CAMPO_NUMERO_DOCUMENTO,
            datosCliente.getNumeroDocumento());
    boolean telefonoOk =
        coincideInput(
            actor, PaginaFormularioPagoTarjeta.CAMPO_TELEFONO, datosCliente.getNumeroTelefono());
    boolean emailOk =
        coincideInput(
            actor, PaginaFormularioPagoTarjeta.CAMPO_EMAIL, datosCliente.getCorreoElectronico());

    return numeroTarjetaOk
        && mesOk
        && anioOk
        && cvvOk
        && cuotasOk
        && titularOk
        && tipoDocOk
        && numeroDocOk
        && telefonoOk
        && emailOk;
  }

  private static boolean coincideSoloDigitos(Actor actor, Target campo, String esperado) {
    if (esperado == null || esperado.trim().isEmpty()) {
      return false;
    }
    String actual = campo.resolveFor(actor).getAttribute("value");
    if (actual == null) {
      return false;
    }
    String esperadoDigitos = esperado.replaceAll("[^0-9]", "");
    String actualDigitos = actual.replaceAll("[^0-9]", "");
    return !esperadoDigitos.isEmpty() && esperadoDigitos.equals(actualDigitos);
  }

  private static boolean coincideInput(Actor actor, Target campo, String esperado) {
    String actual = campo.resolveFor(actor).getAttribute("value");
    return NormalizadorTexto.normalizar(actual).equals(NormalizadorTexto.normalizar(esperado));
  }

  private static boolean coincideSelect(Actor actor, Target selector, String esperado) {
    WebElement seleccionada = new Select(selector.resolveFor(actor)).getFirstSelectedOption();
    String esperadoNorm = NormalizadorTexto.normalizar(esperado);
    String textoNorm = NormalizadorTexto.normalizar(seleccionada.getText());
    String valorNorm = NormalizadorTexto.normalizar(seleccionada.getAttribute("value"));
    return textoNorm.equals(esperadoNorm)
        || valorNorm.equals(esperadoNorm)
        || textoNorm.contains(esperadoNorm)
        || esperadoNorm.contains(textoNorm);
  }
}
