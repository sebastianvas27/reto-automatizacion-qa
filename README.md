# Reto técnico: Analista de Automatización

| Carpeta | Ejercicio | Herramienta |
|---|---|---|
| `01-e2e-serenity` | Compra completa en demoblaze.com | Serenity BDD 5.3.8 + Cucumber |
| `02-api-karate` | Signup y login de api.demoblaze.com | Karate 1.5.2 |
| `03-performance-k6` | Prueba de carga del login de fakestoreapi.com | k6 1.7.1 |
| `04-analisis-resultados` | Análisis de una prueba de carga dada | `InformeResultados.doc` |

Las carpetas 01 a 03 tienen un `readme.txt` con los pasos y un `conclusiones.txt`.

## Resultados del 21/12/2026

| Ejercicio | Resultado |
|---|---|
| E2E | Correcto: 1 escenario, 10 pasos |
| API | Correcto: 5 de 5 escenarios |
| Carga | **Bloqueada por Cloudflare (403).** El script se validó con un simulador local |

Por ese bloqueo, el flujo de **Actions** aparece en rojo. Se dejó así a propósito, para no ocultar que el servicio real no se pudo medir. Los detalles están en `03-performance-k6/conclusiones.txt`.

## Ejecutar sin instalar nada

1. Haz un fork de este repositorio o usa uno propio con este contenido.
2. En la pestaña **Actions**, elige **Pruebas del reto** y pulsa **Run workflow**.
3. Al terminar, los reportes quedan en la carpeta `reportes` de cada ejercicio.

## Ejecutar en una computadora

Requisitos: Java 17 o superior, Maven 3.9, Google Chrome y k6 1.7.1.

```bash
cd 01-e2e-serenity && mvn clean verify
cd ../02-api-karate && mvn clean test
cd ../03-performance-k6 && k6 run scripts/login.js
```
