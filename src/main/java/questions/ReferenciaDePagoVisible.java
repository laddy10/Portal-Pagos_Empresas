package questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import userinterfaces.PaginaPortalPagosEmpresas;

public class ReferenciaDePagoVisible implements Question<Boolean> {

  private final String referenciaEsperada;

  public ReferenciaDePagoVisible(String referenciaEsperada) {
    this.referenciaEsperada = referenciaEsperada;
  }

  public static ReferenciaDePagoVisible conNumero(String referenciaEsperada) {
    return new ReferenciaDePagoVisible(referenciaEsperada);
  }

  @Override
  public Boolean answeredBy(Actor actor) {
    return PaginaPortalPagosEmpresas.REFERENCIA_DE_PAGO_EN_DETALLE
        .of(referenciaEsperada)
        .resolveFor(actor)
        .isVisible();
  }
}
