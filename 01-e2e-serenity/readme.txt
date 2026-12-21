EJERCICIO 1 - PRUEBA E2E DE COMPRA EN DEMOBLAZE

VERSIONES
- Java 17 o superior
- Maven 3.9
- Serenity BDD 5.3.8, Cucumber 7.34.2, JUnit 6.0.3 (Maven las descarga)
- Google Chrome (Selenium consigue el driver)

PASOS
1. Clonar el repositorio y entrar en la carpeta:
      cd 01-e2e-serenity
2. Ejecutar:
      mvn clean verify
   Para ver el navegador mientras corre:
      mvn clean verify -Dheadless.mode=false
3. Abrir el reporte:
      target/site/serenity/index.html

SIN COMPUTADORA
En GitHub: Actions > Pruebas del reto > Run workflow.
El reporte queda en 01-e2e-serenity/reportes.

ESTRUCTURA
- src/test/resources/features/compra.feature    escenario en español
- src/test/java/demoblaze/pasos                 une cada frase con el código
- src/test/java/demoblaze/paginas               elementos y acciones de cada página
- src/test/resources/serenity.conf              navegador y capturas

La tarjeta 4111111111111111 es un número de prueba, no una tarjeta real.
