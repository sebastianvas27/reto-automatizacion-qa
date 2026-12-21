// Imita el login de fakestoreapi para comprobar que el script de k6 funciona.
// NO mide el servicio real: solo valida el script.
const http = require('http');
const fs = require('fs');
const path = require('path');

const csv = fs.readFileSync(path.join(__dirname, '../datos/usuarios.csv'), 'utf8');
const validos = csv.trim().split(/\r?\n/).slice(1); // cada línea es "user,passwd"

http.createServer((peticion, respuesta) => {
  let cuerpo = '';
  peticion.on('data', (parte) => (cuerpo += parte));
  peticion.on('end', () => {
    let correcto = false;
    try {
      const { username, password } = JSON.parse(cuerpo);
      correcto = peticion.url === '/auth/login' && validos.includes(username + ',' + password);
    } catch (e) { /* JSON no válido: se responde 401 */ }

    const demora = 100 + Math.random() * 200; // entre 100 y 300 ms
    setTimeout(() => {
      respuesta.writeHead(correcto ? 201 : 401, { 'Content-Type': 'application/json' });
      respuesta.end(correcto ? '{"token":"simulado"}' : '{"error":"username or password is incorrect"}');
    }, demora);
  });
}).listen(3000, () => console.log('Simulador en http://localhost:3000'));
