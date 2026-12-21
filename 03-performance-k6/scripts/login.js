import http from 'k6/http';
import { check } from 'k6';
import { SharedArray } from 'k6/data';
import exec from 'k6/execution';

// Lee el CSV una sola vez y lo comparte entre todos los usuarios virtuales
const usuarios = new SharedArray('usuarios', function () {
  const lineas = open('../datos/usuarios.csv').trim().split(/\r?\n/);
  return lineas.slice(1).map(function (linea) { // slice(1) salta el encabezado
    const [user, passwd] = linea.split(',');
    return { user, passwd };
  });
});

export const options = {
  scenarios: {
    login: {
      // Lanza un número fijo de peticiones por segundo, aunque el servicio vaya lento
      executor: 'constant-arrival-rate',
      rate: 25, // el ejercicio pide 20 TPS como mínimo: se deja margen
      timeUnit: '1s',
      duration: '2m',
      preAllocatedVUs: 50,
      maxVUs: 100,
    },
  },
  thresholds: {
    http_reqs: ['rate>=20'], // al menos 20 TPS
    http_req_duration: ['p(95)<1500'], // el 95% responde en menos de 1,5 s
    http_req_failed: ['rate<0.03'], // menos del 3% de errores
    checks: ['rate>0.97'],
  },
  summaryTrendStats: ['avg', 'min', 'med', 'p(90)', 'p(95)', 'p(99)', 'max'],
};

export default function () {
  // Recorre los usuarios del CSV por turnos
  const usuario = usuarios[exec.scenario.iterationInTest % usuarios.length];

  const respuesta = http.post(
    'https://fakestoreapi.com/auth/login',
    JSON.stringify({ username: usuario.user, password: usuario.passwd }),
    { headers: { 'Content-Type': 'application/json' }, timeout: '60s' }
  );

  check(respuesta, {
    'estado 200 o 201': (r) => r.status === 200 || r.status === 201,
    'devuelve un token': (r) => String(r.body).includes('"token"'),
    'responde en 1,5 s o menos': (r) => r.timings.duration <= 1500,
  });
}
