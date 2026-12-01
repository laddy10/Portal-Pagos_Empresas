package models;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

public final class DatosPagoPse {

  private static final String ENV_CORREO_ELECTRONICO = "PSE_CORREO_ELECTRONICO";

  private final String numeroCuenta;
  private final String banco;
  private final String titular;
  private final String tipoCliente;
  private final String tipoDocumento;
  private final String numeroDocumento;
  private final String numeroTelefono;
  private final String correoElectronico;
  private final String usuarioBancolombia;

  private DatosPagoPse(
      String numeroCuenta,
      String banco,
      String titular,
      String tipoCliente,
      String tipoDocumento,
      String numeroDocumento,
      String numeroTelefono,
      String correoElectronico,
      String usuarioBancolombia) {
    this.numeroCuenta = numeroCuenta;
    this.banco = banco;
    this.titular = titular;
    this.tipoCliente = tipoCliente;
    this.tipoDocumento = tipoDocumento;
    this.numeroDocumento = numeroDocumento;
    this.numeroTelefono = numeroTelefono;
    this.correoElectronico = correoElectronico;
    this.usuarioBancolombia = usuarioBancolombia;
  }

  public static DatosPagoPse desdeArchivo(String nombrePerfil) {
    String rutaRecurso = "datos/" + nombrePerfil + ".properties";
    Properties propiedades = new Properties();

    try (InputStream entrada =
        DatosPagoPse.class.getClassLoader().getResourceAsStream(rutaRecurso)) {
      if (entrada == null) {
        throw new IllegalStateException(
            "No se encontró el archivo de datos de prueba: " + rutaRecurso);
      }
      try (InputStreamReader lector = new InputStreamReader(entrada, StandardCharsets.UTF_8)) {
        propiedades.load(lector);
      }
    } catch (IOException exception) {
      throw new IllegalStateException(
          "No fue posible leer el archivo de datos de prueba: " + rutaRecurso, exception);
    }

    String correoOverride = System.getenv(ENV_CORREO_ELECTRONICO);
    String correo =
        correoOverride != null && !correoOverride.trim().isEmpty()
            ? correoOverride.trim()
            : obtenerObligatorio(propiedades, "cliente.correoElectronico", rutaRecurso);

    return new DatosPagoPse(
        obtenerObligatorio(propiedades, "cuenta.numero", rutaRecurso),
        obtenerObligatorio(propiedades, "pse.banco", rutaRecurso),
        obtenerObligatorio(propiedades, "cliente.titular", rutaRecurso),
        obtenerObligatorio(propiedades, "pse.tipoCliente", rutaRecurso),
        obtenerObligatorio(propiedades, "cliente.tipoDocumento", rutaRecurso),
        obtenerObligatorio(propiedades, "cliente.numeroDocumento", rutaRecurso),
        obtenerObligatorio(propiedades, "cliente.numeroTelefono", rutaRecurso),
        correo,
        obtenerOpcional(propiedades, "bancolombia.usuario"));
  }

  private static String obtenerOpcional(Properties propiedades, String clave) {
    String valor = propiedades.getProperty(clave);
    return valor == null ? "" : valor.trim();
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

  public String getNumeroCuenta() {
    return numeroCuenta;
  }

  public String getBanco() {
    return banco;
  }

  public String getTitular() {
    return titular;
  }

  public String getTipoCliente() {
    return tipoCliente;
  }

  public String getTipoDocumento() {
    return tipoDocumento;
  }

  public String getNumeroDocumento() {
    return numeroDocumento;
  }

  public String getNumeroTelefono() {
    return numeroTelefono;
  }

  public String getCorreoElectronico() {
    return correoElectronico;
  }

  public String getUsuarioBancolombia() {
    return usuarioBancolombia;
  }
}
