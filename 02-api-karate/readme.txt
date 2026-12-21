EJERCICIO 2 - PRUEBAS DE API DE SIGNUP Y LOGIN

VERSIONES
- Java 17 o superior
- Maven 3.9
- Karate 1.5.2 (Maven la descarga)

PASOS
1. Clonar el repositorio y entrar en la carpeta:
      cd 02-api-karate
2. Ejecutar:
      mvn clean test
3. Abrir el reporte:
      target/karate-reports/karate-summary.html
4. Ver la entrada y la salida de cada caso:
      target/salidas

SIN COMPUTADORA
En GitHub: Actions > Pruebas del reto > Run workflow.
El reporte y las salidas quedan en 02-api-karate/reportes.

CASOS (src/test/java/demoblaze/signup-login.feature)
1. Crear un usuario nuevo en signup
2. Intentar crear un usuario que ya existe
3. Login con usuario y clave correctos
4. Login con clave incorrecta
5. Login con un usuario que no existe (caso adicional)

ENTRADA DE LOS DOS SERVICIOS
   POST, JSON: { "username": "...", "password": "..." }
La página envía la clave en Base64 y la prueba hace lo mismo.
