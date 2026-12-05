package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private String tituloObtenido;

    @Given("Se navega a la pagina {string}")
    public void navegarPagina(String pagina) {
        String url = getClass().getResource("/" + pagina).toString();
        GlobalSteps.driver.get(url);
    }

    @When("Se obtiene el titulo con el driver")
    public void obtenerTitulo() {
        tituloObtenido = GlobalSteps.driver.getTitle();
    }

    @Then("Se verifica que el titulo obtenido es {string}")
    public void verificarTitulo(String tituloEsperado) {
        Assertions.assertEquals(tituloEsperado, tituloObtenido);
    }
}
