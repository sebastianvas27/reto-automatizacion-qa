EJERCICIO 1 DE PERFORMANCE - PRUEBA DE CARGA DEL LOGIN

VERSIONES
- k6 1.7.1
- Node.js 18 o superior (solo para el simulador)

INSTALACION
Descargar k6 1.7.1 de https://github.com/grafana/k6/releases y comprobar con:
      k6 version

PASOS
1. Clonar el repositorio y entrar en la carpeta:
      cd 03-performance-k6
2. Crear la carpeta de reportes:
      mkdir -p reportes
3. Ejecutar:
      k6 run --summary-export reportes/resumen.json scripts/login.js
   Para generar también el reporte HTML (Linux o Mac):
      K6_WEB_DASHBOARD=true K6_WEB_DASHBOARD_EXPORT=reportes/reporte.html k6 run scripts/login.js

VALIDAR EL SCRIPT SIN EL SERVICIO REAL
En una terminal:
      node scripts/servidor-simulado.js
En otra:
      k6 run -e URL_BASE=http://localhost:3000 scripts/login.js
Sirve para comprobar el script, no para medir fakestoreapi.com.

SIN COMPUTADORA
En GitHub: Actions > Pruebas del reto > Run workflow.
Los resultados quedan en 03-performance-k6/reportes/real y reportes/simulador.
La prueba real aparece en rojo mientras Cloudflare la bloquee (ver conclusiones.txt).

ESCENARIO
- Servicio: POST https://fakestoreapi.com/auth/login
- Datos: datos/usuarios.csv, los cinco usuarios por turnos
- Carga: 25 peticiones por segundo durante 2 minutos (unas 3000 en total)

CRITERIOS DE ACEPTACION
- Al menos 20 TPS
- El 95% de las respuestas en menos de 1,5 segundos
- Menos del 3% de errores
Si alguno no se cumple, k6 termina con error.
