Feature: Login
  # Тестируем функциональность входа в аккаунт на сайте sconto.de

  Scenario: Success login
    # Полный сценарий успешного входа — от открытия сайта до проверки имени
    Given User is on HomePage
    When User clicks on Login icon
    And User enters correct data
    And User clicks on Anmelden button
    And User clicks on User status
    Then User verifies his name is displayed