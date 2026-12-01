package runners;

import cucumber.api.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

/**
 * Runner general. Cambie el valor de {@code tags} para elegir qué escenarios ejecutar.
 *
 * <p>Ejemplos:
 *
 * <ul>
 *   <li>Un escenario: {@code "@pago_pse"}
 *   <li>Varios: {@code "@pago_pse or @pago_tarjeta_credito_debito"}
 *   <li>Todos los escenarios de pago: {@code "@portal_claro_empresas"}
 * </ul>
 *
 * <p>Tags disponibles (ver src/test/resources/features/portal_claro_empresas.feature):
 *
 * <ul>
 *   <li>@portal_claro_empresas
 *   <li>@pago_pse
 *   <li>@pago_tarjeta_credito_debito
 *   <li>@pago_boton_bancolombia
 * </ul>
 *
 * <p>Ejecutar: clic derecho sobre esta clase en el IDE &gt; Run, o por consola: {@code
 * .\gradlew.bat clean test --tests runners.GeneralRunner}
 */
@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "src/test/resources/features",
    glue = "stepDefinitions",
    tags = {"@pago_pse"},
    plugin = {"pretty"})
public class GeneralRunner {}
