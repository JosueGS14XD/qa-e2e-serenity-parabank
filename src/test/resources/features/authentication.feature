Feature: Parabank - Registro e inicio de sesión

  Scenario: Registrar un nuevo usuario exitosamente
    Given que el usuario ingresa al portal de Parabank
    When el usuario se registra con:
      | firstName | Juan |
      | lastName  | Perez |
      | address   | Av. Siempre Viva 123 |
      | city      | Guayaquil |
      | state     | Guayas |
      | zipCode   | 090101 |
      | phone     | 0999999999 |
      | ssn       | 1234567890 |
      | username  | qa_user_auto |
      | password  | Sofka1234* |
    Then el sistema muestra el mensaje de éxito de registro

  Scenario: Iniciar sesión exitosamente
    Given que el usuario ya está registrado en Parabank
    When el usuario inicia sesión con usuario "qa_user_auto" y clave "Sofka1234*"
    Then el sistema muestra la página de bienvenida
