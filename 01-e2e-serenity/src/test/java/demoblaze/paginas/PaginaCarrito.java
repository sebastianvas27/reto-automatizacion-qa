package demoblaze.paginas;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@DefaultUrl("https://www.demoblaze.com/cart.html")
public class PaginaCarrito extends PageObject {

    private static final By FILAS = By.cssSelector("#tbodyid tr.success");
    private static final By NOMBRES = By.cssSelector("#tbodyid tr.success td:nth-child(2)");
    private static final By TOTAL = By.id("totalp");
    private static final By MODAL = By.id("orderModal");
    private static final By HACER_PEDIDO = By.xpath("//button[text()='Place Order']");
    private static final By COMPRAR = By.xpath("//button[text()='Purchase']");
    private static final By TITULO_CONFIRMACION = By.cssSelector(".sweet-alert > h2");
    private static final By DETALLE_CONFIRMACION = By.cssSelector(".sweet-alert > p");

    private WebDriverWait espera() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(15));
    }

    /** Cada fila llega en una petición distinta: hay que esperar a que estén todas. */
    public List<String> productos(int cantidadEsperada) {
        espera().until(ExpectedConditions.numberOfElementsToBe(FILAS, cantidadEsperada));
        return getDriver().findElements(NOMBRES).stream().map(e -> e.getText()).toList();
    }

    public int total() {
        return Integer.parseInt($(TOTAL).waitUntilVisible().getText());
    }

    public void completarFormulario(Map<String, String> datos) {
        $(HACER_PEDIDO).waitUntilClickable().click();
        // Espera a que termine la animación de la ventana antes de escribir
        espera().until(ExpectedConditions.attributeToBe(MODAL, "opacity", "1"));

        $(By.id("name")).waitUntilVisible().type(datos.get("nombre"));
        $(By.id("country")).type(datos.get("pais"));
        $(By.id("city")).type(datos.get("ciudad"));
        $(By.id("card")).type(datos.get("tarjeta"));
        $(By.id("month")).type(datos.get("mes"));
        $(By.id("year")).type(datos.get("anio"));
    }

    public void comprar() {
        $(COMPRAR).waitUntilClickable().click();
    }

    public String tituloConfirmacion() {
        return $(TITULO_CONFIRMACION).waitUntilVisible().getText();
    }

    public String detalleConfirmacion() {
        return $(DETALLE_CONFIRMACION).waitUntilVisible().getText();
    }
}
