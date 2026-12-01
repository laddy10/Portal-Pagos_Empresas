package userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class PaginaBotonBancolombia {

  public static final Target MENSAJE_BIENVENIDA =
      Target.the("mensaje de bienvenida de Botón Bancolombia")
          .located(
              By.xpath(
                  "//*[not(self::script) and not(self::style)"
                      + " and (contains(normalize-space(.), 'Te damos la bienvenida')"
                      + " or contains(normalize-space(.), 'Bienvenido'))"
                      + " and not(.//*[contains(normalize-space(.), 'Te damos la bienvenida')"
                      + " or contains(normalize-space(.), 'Bienvenido')])]"));

  public static final Target CAMPO_USUARIO =
      Target.the("campo Usuario en Botón Bancolombia")
          .located(
              By.xpath(
                  "//input[@id='username' or @name='username' or @id='usuario' or @name='usuario'"
                      + " or @type='text' or @type='email']"));

  private PaginaBotonBancolombia() {}
}
