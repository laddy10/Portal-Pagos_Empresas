package utils;

import java.text.Normalizer;

public final class NormalizadorTexto {

  private NormalizadorTexto() {}

  public static String normalizar(String texto) {
    if (texto == null) {
      return "";
    }
    String sinTildes =
        Normalizer.normalize(texto, Normalizer.Form.NFD)
            .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    String guionesUnificados = sinTildes.replaceAll("[\\u2010-\\u2015\\u2212]", "-");
    return guionesUnificados.replaceAll("\\s+", " ").trim().toLowerCase();
  }

  public static boolean esOpcionPseNequiDaviplata(String objetivo) {
    String norm = normalizar(objetivo);
    return norm.contains("pse") || (norm.contains("nequi") && norm.contains("daviplata"));
  }

  public static boolean coincideTextoFlexible(String textoActual, String objetivo) {
    String actualNorm = normalizar(textoActual);
    String objetivoNorm = normalizar(objetivo);
    if (actualNorm.isEmpty() || objetivoNorm.isEmpty()) {
      return false;
    }
    if (actualNorm.contains(objetivoNorm)) {
      return true;
    }
    String[] palabrasClave = objetivoNorm.split("[^a-z0-9]+");
    int validas = 0;
    for (String palabra : palabrasClave) {
      if (palabra.length() >= 2) {
        validas++;
        if (!actualNorm.contains(palabra)) {
          return false;
        }
      }
    }
    return validas > 0;
  }
}
