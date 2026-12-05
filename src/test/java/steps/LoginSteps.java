package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginSteps {

    @Given("Se navega a la pagina de Login")
    public void navegarPagina() {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("Se muestra el titulo de la pagina {string}")
    public void verificarTitulo(String tituloEsperado) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
