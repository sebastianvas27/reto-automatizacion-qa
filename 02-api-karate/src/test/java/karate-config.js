function fn() {
  karate.configure('connectTimeout', 10000);
  karate.configure('readTimeout', 10000);
  return { urlApi: 'https://api.demoblaze.com' };
}
