package stepDefinitions;

import cucumber.api.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

public class InfraestructuraWebStepDefinitions {

  @Before
  public void prepararEscenario() {
    if (Boolean.parseBoolean(System.getProperty("chrome.perfil.persistente", "true"))) {
      // Chrome con perfil persistente: ver drivers.ChromePerfilPersistente
      System.setProperty("webdriver.driver", "provided");
      System.setProperty("webdriver.provided.type", "chromepersistente");
      System.setProperty("webdriver.provided.chromepersistente", "drivers.ChromePerfilPersistente");
    } else {
      WebDriverManager.chromedriver().setup();
      System.setProperty("webdriver.driver", "chrome");
    }

    OnStage.setTheStage(new OnlineCast());
  }
}
