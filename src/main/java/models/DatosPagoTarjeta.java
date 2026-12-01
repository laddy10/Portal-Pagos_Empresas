package models;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class DatosPagoTarjeta {

  private final String numeroTarjeta;
  private final String mesVencimiento;
  private final String anioVencimiento;
  private final String codigoSeguridad;
  private final String cuotas;

  private DatosPagoTarjeta(
      String numeroTarjeta,
      String mesVencimiento,
      String anioVencimiento,
      String codigoSeguridad,
      String cuotas) {
    this.numeroTarjeta = numeroTarjeta;
    this.mesVencimiento = mesVencimiento;
    this.anioVencimiento = anioVencimiento;
    this.codigoSeguridad = codigoSeguridad;
    this.cuotas = cuotas;
  }

  public static DatosPagoTarjeta desdeArchivo(String nombrePerfil) {
    String rutaRecurso = "datos/" + nombrePerfil + ".properties";
    Properties propiedades = new Properties();

    try (InputStream entrada =
        DatosPagoTarjeta.class.getClassLoader().getResourceAsStream(rutaRecurso)) {
      if (entrada == null) {
        throw new IllegalStateException(
            "No se encontró el archivo de datos de tarjeta: " + rutaRecurso);
      }
      try (InputStreamReader lector = new InputStreamReader(entrada, StandardCharsets.UTF_8)) {
        propiedades.load(lector);
      }
    } catch (IOException exception) {
      throw new IllegalStateException(
          "No fue posible leer el archivo de datos de tarjeta: " + rutaRecurso, exception);
    }

    return new DatosPagoTarjeta(
        obtenerObligatorio(propiedades, "tarjeta.numero", rutaRecurso),
        obtenerObligatorio(propiedades, "tarjeta.mesVencimiento", rutaRecurso),
        obtenerObligatorio(propiedades, "tarjeta.anioVencimiento", rutaRecurso),
        obtenerObligatorio(propiedades, "tarjeta.codigoSeguridad", rutaRecurso),
        obtenerObligatorio(propiedades, "tarjeta.cuotas", rutaRecurso));
  }

  private static String obtenerObligatorio(
      Properties propiedades, String clave, String rutaRecurso) {
    String valor = propiedades.getProperty(clave);
    if (valor == null || valor.trim().isEmpty()) {
      throw new IllegalStateException(
          "Falta la propiedad obligatoria '" + clave + "' en " + rutaRecurso);
    }
    return valor.trim();
  }

  public String getNumeroTarjeta() {
    return numeroTarjeta;
  }

  public String getMesVencimiento() {
    return mesVencimiento;
  }

  public String getAnioVencimiento() {
    return anioVencimiento;
  }

  public String getCodigoSeguridad() {
    return codigoSeguridad;
  }

  public String getCuotas() {
    return cuotas;
  }
}
