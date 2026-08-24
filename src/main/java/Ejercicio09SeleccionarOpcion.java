import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ejercicio09SeleccionarOpcion {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/dropdown");

            WebElement combo = navegador.findElement(By.id("dropdown"));
            Select opciones = new Select(combo);

            opciones.selectByValue("1");

            String seleccion = opciones.getFirstSelectedOption().getText();
            System.out.println("Opcion seleccionada: " + seleccion);
            System.out.println("Resultado: " + ("Option 1".equals(seleccion) ? "correcto" : "incorrecto"));
        } finally {
            navegador.quit();
        }
    }
}
