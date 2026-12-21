package demoblaze.pasos;

import demoblaze.paginas.PaginaCarrito;
import demoblaze.paginas.PaginaInicio;
import demoblaze.paginas.PaginaProducto;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import static org.assertj.core.api.Assertions.assertThat;

/** Une cada frase del archivo compra.feature con el código que la ejecuta. */
public class PasosCompra {

    // Serenity crea estas páginas automáticamente
    PaginaInicio inicio;
    PaginaProducto producto;
    PaginaCarrito carrito;

    private int sumaDePrecios = 0;

    @Dado("que el cliente está en la página principal")
    public void abrirTienda() {
        inicio.open();
    }

    @Cuando("agrega al carrito el producto {string}")
    public void agregarProducto(String nombre) {
        inicio.open();
        inicio.elegirProducto(nombre);
        sumaDePrecios += producto.agregarAlCarrito(nombre);
    }

    @Cuando("abre el carrito")
    public void abrirCarrito() {
        carrito.open();
    }

    @Entonces("ve en el carrito los productos {string} y {string}")
    public void verificarProductos(String primero, String segundo) {
        assertThat(carrito.productos(2)).containsExactlyInAnyOrder(primero, segundo);
    }

    @Entonces("el total es la suma de los precios")
    public void verificarTotal() {
        assertThat(carrito.total()).isEqualTo(sumaDePrecios);
    }

    @Cuando("completa el formulario de compra con:")
    public void completarFormulario(DataTable datos) {
        carrito.completarFormulario(datos.asMap());
    }

    @Cuando("finaliza la compra")
    public void finalizarCompra() {
        carrito.comprar();
    }

    @Entonces("ve el mensaje {string}")
    public void verificarMensaje(String mensaje) {
        assertThat(carrito.tituloConfirmacion()).isEqualTo(mensaje);
    }

    @Entonces("la confirmación muestra el total y el nombre {string}")
    public void verificarDetalle(String nombre) {
        assertThat(carrito.detalleConfirmacion())
                .contains("Amount: " + sumaDePrecios + " USD")
                .contains("Name: " + nombre);
    }
}
