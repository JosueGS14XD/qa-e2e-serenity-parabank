QA E2E Serenity - Parabank
=========================

Proyecto de automatización E2E con Serenity BDD + Screenplay + Cucumber para Parabank.
Flujos automatizados:
1) Registro de usuario
2) Inicio de sesión

URL bajo prueba:
https://parabank.parasoft.com/parabank/index.htm


REQUISITOS
----------
- Java JDK 11 instalado
- Maven instalado (mvn)
- Google Chrome instalado
- Git (opcional, solo si deseas clonar)

Verificar versiones:
- java -version
- mvn -version


ESTRUCTURA DEL PROYECTO
-----------------------
- src/test/resources/features        -> Features (Gherkin)
- src/test/java/com/sofka/qa/runners -> Runner
- src/test/java/com/sofka/qa/stepdefinitions -> Step Definitions
- src/test/java/com/sofka/qa/tasks   -> Tasks (Screenplay)
- src/test/java/com/sofka/qa/ui      -> UI Targets/Page
- src/test/java/com/sofka/qa/questions -> Questions (validaciones)


EJECUCIÓN PASO A PASO
---------------------
1) Clonar repositorio:
   git clone <URL_DEL_REPO>
   cd qa-e2e-serenity-parabank

2) Ejecutar pruebas:
   mvn clean test

3) Ver resultados en consola:
   Al finalizar, Maven debe mostrar BUILD SUCCESS y el número de escenarios ejecutados.


REPORTES (SERENITY)
-------------------
Luego de ejecutar:
- El reporte queda en:
  target/site/serenity/index.html

Abrirlo en el navegador:
- Windows:
  start target\site\serenity\index.html
- Mac:
  open target/site/serenity/index.html
- Linux:
  xdg-open target/site/serenity/index.html


NOTAS
-----
- El navegador Chrome se abrirá automáticamente durante la ejecución.
- Si el usuario ya existe (username repetido), el escenario de registro puede fallar.
  En ese caso, cambiar el username en el feature (DataTable) y re-ejecutar.
