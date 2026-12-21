# language: es
Característica: Compra en Demoblaze
  Como cliente de la tienda
  Quiero agregar productos al carrito y pagar
  Para recibir la confirmación de mi compra

  Escenario: Comprar dos productos como invitado
    Dado que el cliente está en la página principal
    Cuando agrega al carrito el producto "Samsung galaxy s6"
    Y agrega al carrito el producto "Sony vaio i5"
    Y abre el carrito
    Entonces ve en el carrito los productos "Samsung galaxy s6" y "Sony vaio i5"
    Y el total es la suma de los precios
    Cuando completa el formulario de compra con:
      | nombre  | Cliente Prueba   |
      | pais    | Ecuador          |
      | ciudad  | Guayaquil        |
      | tarjeta | 4111111111111111 |
      | mes     | 12               |
      | anio    | 2030             |
    Y finaliza la compra
    Entonces ve el mensaje "Thank you for your purchase!"
    Y la confirmación muestra el total y el nombre "Cliente Prueba"
