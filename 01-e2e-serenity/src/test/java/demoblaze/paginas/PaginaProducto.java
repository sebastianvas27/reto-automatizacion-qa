package demoblaze.paginas;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaginaProducto extends PageObject {

    private static final By NOMBRE = By.cssSelector("#tbodyid h2.name");
    private static final By PRECIO = By.cssSelector("#tbodyid h3.price-container");
    private static final By AGREGAR = By.linkText("Add to cart");

    /** Agrega el producto y devuelve su precio. */
    public int agregarAlCarrito(String nombreEsperado) {
        WebDriverWait espera = new WebDriverWait(getDriver(), Duration.ofSeconds(15));
        espera.until(ExpectedConditions.textToBe(NOMBRE, nombreEsperado));

        // El texto es "$360 *includes tax": se queda solo con los dígitos
        int precio = Integer.parseInt($(PRECIO).getText().replaceAll("\\D", ""));

        $(AGREGAR).waitUntilClickable().click();

        // La tienda confirma con una alerta del navegador, que tarda un momento en salir
        Alert alerta = espera.until(ExpectedConditions.alertIsPresent());
        String mensaje = alerta.getText();
        alerta.accept();
        if (!mensaje.startsWith("Product added")) {
            throw new AssertionError("No se agregó el producto. Mensaje: " + mensaje);
        }
        return precio;
    }
}
