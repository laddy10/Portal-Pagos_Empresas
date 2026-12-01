package stepDefinitions;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import cucumber.api.java.es.Cuando;
import cucumber.api.java.es.Dado;
import cucumber.api.java.es.Entonces;
import interactions.ResolverRecaptcha;
import java.util.Collections;
import java.util.List;
import models.DatosPagoPse;
import models.DatosPagoTarjeta;
import net.serenitybdd.screenplay.actors.OnStage;
import questions.BancoPopularPseCargo;
import questions.BotonBancolombiaCargo;
import questions.BotonIngresarBancoHabilitado;
import questions.CuentaFueAgregada;
import questions.FormularioPagoPseCargo;
import questions.FormularioPagoTarjetaCargo;
import questions.FormularioPagoTarjetaDiligenciado;
import questions.MedioDePagoSeleccionado;
import questions.PagaEnLineaCargo;
import questions.ReferenciaDePagoVisible;
import questions.TextosFaltantesEnPagina;
import tasks.AbrirPortalClaroEmpresas;
import tasks.AgregarCuenta;
import tasks.CerrarInformacionImportante;
import tasks.ConfirmarFormularioPagoPse;
import tasks.ConfirmarHaciaBotonBancolombia;
import tasks.ConfirmarMedioDePago;
import tasks.ContinuarAPagaEnLinea;
import tasks.DiligenciarAccesoBancoPopular;
import tasks.DiligenciarFormularioPagoPse;
import tasks.DiligenciarFormularioPagoTarjeta;
import tasks.IngresarNumeroCuenta;
import tasks.SeleccionarMedioDePago;
import tasks.SeleccionarPagoSolucionesFijas;
import userinterfaces.PaginaFormularioPagoTarjeta;

public class PortalClaroEmpresasStepDefinitions {

  private static final String CLAVE_DATOS_PAGO_PSE = "datosPagoPse";
  private static final String CLAVE_DATOS_PAGO_TARJETA = "datosPagoTarjeta";

  @Dado("^que el usuario accede al portal Claro Empresas con los datos de prueba \"([^\"]*)\"$")
  public void accederAlPortalConDatosDePrueba(String perfilDatos) {
    DatosPagoPse datos = DatosPagoPse.desdeArchivo(perfilDatos);
    OnStage.theActorCalled("Usuario").remember(CLAVE_DATOS_PAGO_PSE, datos);
    OnStage.theActorInTheSpotlight().attemptsTo(AbrirPortalClaroEmpresas.enElNavegador());
  }

  @Cuando("^cierra el modal Información Importante$")
  public void cerrarModalInformacionImportante() {
    OnStage.theActorInTheSpotlight().attemptsTo(CerrarInformacionImportante.conEntendido());
  }

  @Cuando("^selecciona Pago Soluciones Fijas$")
  public void seleccionarPagoSolucionesFijas() {
    OnStage.theActorInTheSpotlight().attemptsTo(SeleccionarPagoSolucionesFijas.fijas());
  }

  @Cuando("^ingresa la cuenta de pago$")
  public void ingresarLaCuentaDePago() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    OnStage.theActorInTheSpotlight().attemptsTo(IngresarNumeroCuenta.con(datos.getNumeroCuenta()));
  }

  @Cuando("^valida la verificación de seguridad$")
  public void validarVerificacionDeSeguridad() {
    OnStage.theActorInTheSpotlight().attemptsTo(ResolverRecaptcha.enElCheckbox());
  }

  @Entonces("^la verificación de seguridad debería quedar aprobada$")
  public void verificarSeguridadAprobada() {
    Boolean aprobado =
        OnStage.theActorInTheSpotlight().recall(ResolverRecaptcha.RECAPTCHA_APROBADO);
    Boolean requirioDesafio =
        OnStage.theActorInTheSpotlight().recall(ResolverRecaptcha.RECAPTCHA_REQUIRIO_DESAFIO);

    System.out.println("RECAPTCHA_REQUIRIO_DESAFIO=" + requirioDesafio);
    assertThat("La verificación de seguridad debería quedar aprobada", aprobado, is(true));
  }

  @Cuando("^agrega la cuenta de pago$")
  public void agregarLaCuentaDePago() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    OnStage.theActorInTheSpotlight().attemptsTo(AgregarCuenta.conNumero(datos.getNumeroCuenta()));
  }

  @Entonces("^la cuenta de pago debería quedar agregada$")
  public void verificarCuentaDePagoAgregada() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    boolean cuentaAgregada =
        OnStage.theActorInTheSpotlight()
            .asksFor(CuentaFueAgregada.conNumero(datos.getNumeroCuenta()));

    assertThat(
        "La cuenta "
            + datos.getNumeroCuenta()
            + " debería mostrarse agregada con la opción Eliminar",
        cuentaAgregada,
        is(true));
  }

  @Cuando("^continúa hacia Paga en línea$")
  public void continuarHaciaPagaEnLinea() {
    OnStage.theActorInTheSpotlight().attemptsTo(ContinuarAPagaEnLinea.ahora());
  }

  @Entonces("^debería ingresar a la pantalla Paga en línea$")
  public void verificarIngresoAPagaEnLinea() {
    boolean pagaEnLineaCargo =
        OnStage.theActorInTheSpotlight().asksFor(PagaEnLineaCargo.correctamente());

    assertThat(
        "Debería haber ingresado a la pantalla Paga en línea (confirmacion.php)",
        pagaEnLineaCargo,
        is(true));
  }

  @Entonces("^deberían mostrarse los textos de detalle del pago:$")
  public void verificarTextosDeDetalleDelPago(List<String> textosEsperados) {
    List<String> faltantes =
        OnStage.theActorInTheSpotlight().asksFor(TextosFaltantesEnPagina.para(textosEsperados));

    assertThat(
        "Faltan textos esperados en la pantalla Paga en línea: " + faltantes,
        faltantes,
        is(Collections.emptyList()));
  }

  @Entonces("^debería mostrarse la referencia de pago en el detalle$")
  public void verificarReferenciaDePagoEnElDetalle() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    boolean referenciaVisible =
        OnStage.theActorInTheSpotlight()
            .asksFor(ReferenciaDePagoVisible.conNumero(datos.getNumeroCuenta()));

    assertThat(
        "La referencia de pago "
            + datos.getNumeroCuenta()
            + " debería mostrarse en Detalle de tu pago",
        referenciaVisible,
        is(true));
  }

  @Cuando("^selecciona el medio de pago \"([^\"]*)\"$")
  public void seleccionarMedioDePago(String medioDePago) {
    OnStage.theActorInTheSpotlight().attemptsTo(SeleccionarMedioDePago.conNombre(medioDePago));
  }

  @Entonces("^el medio de pago \"([^\"]*)\" debería quedar seleccionado$")
  public void verificarMedioDePagoSeleccionado(String medioDePago) {
    boolean seleccionado =
        OnStage.theActorInTheSpotlight().asksFor(MedioDePagoSeleccionado.es(medioDePago));

    assertThat(
        "El medio de pago " + medioDePago + " debería quedar seleccionado", seleccionado, is(true));
  }

  @Cuando("^confirma el medio de pago$")
  public void confirmarMedioDePago() {
    OnStage.theActorInTheSpotlight().attemptsTo(ConfirmarMedioDePago.ahora());
  }

  @Cuando("^confirma el medio de pago hacia el formulario de tarjeta$")
  public void confirmarMedioDePagoHaciaFormularioTarjeta() {
    OnStage.theActorInTheSpotlight()
        .attemptsTo(
            ConfirmarMedioDePago.esperando(
                PaginaFormularioPagoTarjeta.FORMULARIO_PAGO_TARJETA,
                "Ingreso al formulario de pago con tarjeta"));
  }

  @Cuando("^confirma el medio de pago hacia Botón Bancolombia$")
  public void confirmarMedioDePagoHaciaBotonBancolombia() {
    OnStage.theActorInTheSpotlight().attemptsTo(ConfirmarHaciaBotonBancolombia.ahora());
  }

  @Entonces("^debería ser direccionado a la pantalla de bienvenida de Botón Bancolombia$")
  public void verificarDireccionamientoABotonBancolombia() {
    boolean bancolombiaCargo =
        OnStage.theActorInTheSpotlight().asksFor(BotonBancolombiaCargo.correctamente());

    assertThat(
        "Debería haberse direccionado a la pantalla de bienvenida de Botón Bancolombia con el"
            + " campo de usuario visible",
        bancolombiaCargo,
        is(true));
  }

  @Entonces("^debería ser direccionado al formulario de pago con tarjeta$")
  public void verificarDireccionamientoAlFormularioDePagoConTarjeta() {
    boolean formularioCargo =
        OnStage.theActorInTheSpotlight().asksFor(FormularioPagoTarjetaCargo.correctamente());

    assertThat(
        "Debería haberse direccionado al formulario de pago con tarjeta (pagos.php) con sus"
            + " campos requeridos visibles",
        formularioCargo,
        is(true));
  }

  @Cuando("^diligencia el formulario de pago con tarjeta usando el perfil \"([^\"]*)\"$")
  public void diligenciarFormularioDePagoConTarjeta(String perfilTarjeta) {
    DatosPagoPse datosCliente = obtenerDatosPagoPse();
    DatosPagoTarjeta datosTarjeta = DatosPagoTarjeta.desdeArchivo(perfilTarjeta);
    OnStage.theActorInTheSpotlight().remember(CLAVE_DATOS_PAGO_TARJETA, datosTarjeta);
    OnStage.theActorInTheSpotlight()
        .attemptsTo(DiligenciarFormularioPagoTarjeta.conDatos(datosCliente, datosTarjeta));
  }

  @Entonces("^el formulario de pago con tarjeta debería contener los datos esperados$")
  public void verificarFormularioDePagoConTarjetaDiligenciado() {
    DatosPagoPse datosCliente = obtenerDatosPagoPse();
    DatosPagoTarjeta datosTarjeta = obtenerDatosPagoTarjeta();
    boolean diligenciado =
        OnStage.theActorInTheSpotlight()
            .asksFor(FormularioPagoTarjetaDiligenciado.conDatos(datosCliente, datosTarjeta));

    assertThat(
        "Todos los campos requeridos del formulario de pago con tarjeta deberían contener los"
            + " datos esperados",
        diligenciado,
        is(true));
  }

  @Entonces("^debería ser direccionado al formulario de pago PSE$")
  public void verificarDireccionamientoAlFormularioDePagoPse() {
    boolean formularioCargo =
        OnStage.theActorInTheSpotlight().asksFor(FormularioPagoPseCargo.correctamente());

    assertThat(
        "Debería haberse direccionado al formulario de pago PSE (pagos.php)",
        formularioCargo,
        is(true));
  }

  @Entonces("^deberían mostrarse los textos del resumen de pago:$")
  public void verificarTextosDelResumenDePago(List<String> textosEsperados) {
    List<String> faltantes =
        OnStage.theActorInTheSpotlight().asksFor(TextosFaltantesEnPagina.para(textosEsperados));

    assertThat(
        "Faltan textos esperados en el resumen del formulario de pago: " + faltantes,
        faltantes,
        is(Collections.emptyList()));
  }

  @Cuando("^diligencia el formulario de pago PSE$")
  public void diligenciarFormularioDePagoPse() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    OnStage.theActorInTheSpotlight().attemptsTo(DiligenciarFormularioPagoPse.conDatos(datos));
  }

  @Cuando("^confirma el formulario de pago PSE$")
  public void confirmarFormularioDePagoPse() {
    OnStage.theActorInTheSpotlight().attemptsTo(ConfirmarFormularioPagoPse.ahora());
  }

  @Entonces("^debería ser direccionado al portal bancario configurado$")
  public void verificarDireccionamientoAlPortalBancario() {
    boolean bancoCargo =
        OnStage.theActorInTheSpotlight().asksFor(BancoPopularPseCargo.correctamente());

    assertThat(
        "Debería haberse direccionado al formulario de Banco Popular PSE", bancoCargo, is(true));
  }

  @Cuando("^diligencia las credenciales de prueba en el portal bancario$")
  public void diligenciarCredencialesEnElPortalBancario() {
    DatosPagoPse datos = obtenerDatosPagoPse();
    OnStage.theActorInTheSpotlight()
        .attemptsTo(DiligenciarAccesoBancoPopular.conDocumento(datos.getNumeroDocumento()));
  }

  @Entonces("^el botón Ingresar del portal bancario debería quedar habilitado$")
  public void verificarBotonIngresarHabilitado() {
    boolean botonHabilitado =
        OnStage.theActorInTheSpotlight().asksFor(BotonIngresarBancoHabilitado.correctamente());

    assertThat(
        "El botón Ingresar del banco Popular debería estar habilitado", botonHabilitado, is(true));
  }

  private static DatosPagoPse obtenerDatosPagoPse() {
    DatosPagoPse datos = OnStage.theActorInTheSpotlight().recall(CLAVE_DATOS_PAGO_PSE);
    if (datos == null) {
      throw new IllegalStateException(
          "No se han cargado los datos de prueba PSE en el escenario actual.");
    }
    return datos;
  }

  private static DatosPagoTarjeta obtenerDatosPagoTarjeta() {
    DatosPagoTarjeta datos = OnStage.theActorInTheSpotlight().recall(CLAVE_DATOS_PAGO_TARJETA);
    if (datos == null) {
      throw new IllegalStateException(
          "No se han cargado los datos de prueba de tarjeta en el escenario actual.");
    }
    return datos;
  }
}
