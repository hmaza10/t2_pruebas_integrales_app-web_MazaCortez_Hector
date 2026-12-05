package steps;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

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


    @When("Se completa el formulario con el username {string} y el password {string}")
    public void completarFormulario(String username, String password) {
        GlobalSteps.driver.findElement(By.id("username")).sendKeys(username);
        GlobalSteps.driver.findElement(By.id("password")).sendKeys(password);
        GlobalSteps.driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se verifica que el mensaje es {string}")
    public void verificarMensaje(String mensajeEsperado) {
        String mensaje = GlobalSteps.driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals(mensajeEsperado, mensaje);
    }
}
