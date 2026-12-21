package demoblaze.paginas;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://www.demoblaze.com/")
public class PaginaInicio extends PageObject {

    public void elegirProducto(String nombre) {
        $(By.linkText(nombre)).waitUntilClickable().click();
    }
}
