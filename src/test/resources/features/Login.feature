Feature: Login ACME Bank
  Background: Precondicion
    Given Se navega a la pagina "login_acmebank.html"

    Scenario: Pagina de login cargada
      When Se obtiene el titulo con el driver
      Then Se verifica que el titulo obtenido es "ACME Bank - Login"