package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import userinterfaces.PaginaFormularioPagoTarjeta;

public class FormularioPagoTarjetaCargo implements Question<Boolean> {

  public static FormularioPagoTarjetaCargo correctamente() {
    return new FormularioPagoTarjetaCargo();
  }

  @Override
  public Boolean answeredBy(Actor actor) {
    String urlActual = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
    boolean urlPagos = urlActual != null && urlActual.toLowerCase().contains("pagos.php");

    boolean numeroTarjetaVisible =
        PaginaFormularioPagoTarjeta.CAMPO_NUMERO_TARJETA.resolveFor(actor).isVisible();
    boolean mesVencimientoVisible =
        PaginaFormularioPagoTarjeta.SELECT_MES_VENCIMIENTO.resolveFor(actor).isVisible();
    boolean anioVencimientoVisible =
        PaginaFormularioPagoTarjeta.SELECT_ANIO_VENCIMIENTO.resolveFor(actor).isVisible();
    boolean codigoSeguridadVisible =
        PaginaFormularioPagoTarjeta.CAMPO_CODIGO_SEGURIDAD.resolveFor(actor).isVisible();
    boolean cuotasVisible = PaginaFormularioPagoTarjeta.SELECT_CUOTAS.resolveFor(actor).isVisible();
    boolean nombreTarjetaVisible =
        PaginaFormularioPagoTarjeta.CAMPO_NOMBRE_TARJETA.resolveFor(actor).isVisible();
    boolean tipoDocumentoVisible =
        PaginaFormularioPagoTarjeta.SELECT_TIPO_DOCUMENTO.resolveFor(actor).isVisible();
    boolean numeroDocumentoVisible =
        PaginaFormularioPagoTarjeta.CAMPO_NUMERO_DOCUMENTO.resolveFor(actor).isVisible();
    boolean telefonoVisible =
        PaginaFormularioPagoTarjeta.CAMPO_TELEFONO.resolveFor(actor).isVisible();
    boolean emailVisible = PaginaFormularioPagoTarjeta.CAMPO_EMAIL.resolveFor(actor).isVisible();

    return urlPagos
        && numeroTarjetaVisible
        && mesVencimientoVisible
        && anioVencimientoVisible
        && codigoSeguridadVisible
        && cuotasVisible
        && nombreTarjetaVisible
        && tipoDocumentoVisible
        && numeroDocumentoVisible
        && telefonoVisible
        && emailVisible;
  }
}
