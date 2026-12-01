package userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class PaginaFormularioPagoTarjeta {

  public static final Target CAMPO_NUMERO_TARJETA =
      Target.the("campo Número de tarjeta").located(By.id("NUMERO_TARJETA"));

  public static final Target SELECT_MES_VENCIMIENTO =
      Target.the("selector Mes de vencimiento").located(By.id("FECHA_VENC_MES"));

  public static final Target SELECT_ANIO_VENCIMIENTO =
      Target.the("selector Año de vencimiento").located(By.id("FECHA_VENC_ANNO"));

  public static final Target CAMPO_CODIGO_SEGURIDAD =
      Target.the("campo Código de seguridad").located(By.id("CODIGO_SEGURIDAD"));

  public static final Target SELECT_CUOTAS =
      Target.the("selector Cuotas").located(By.id("CUOTAS"));

  public static final Target CAMPO_NOMBRE_TARJETA =
      Target.the("campo Nombre del titular de la tarjeta").located(By.id("NOMBRE_TARJETA"));

  public static final Target SELECT_TIPO_DOCUMENTO =
      Target.the("selector Documento de Identificación").located(By.id("TIPO_DOCUMENTO"));

  public static final Target CAMPO_NUMERO_DOCUMENTO =
      Target.the("campo Número Documento").located(By.id("NUMERO_DOCUMENTO"));

  public static final Target CAMPO_TELEFONO =
      Target.the("campo Número Teléfono").located(By.id("TELEFONO"));

  public static final Target CAMPO_EMAIL =
      Target.the("campo Correo Electrónico").located(By.id("EMAIL"));

  public static final Target FORMULARIO_PAGO_TARJETA = CAMPO_NUMERO_TARJETA;

  private PaginaFormularioPagoTarjeta() {}
}
