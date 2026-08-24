import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio02Encabezado {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://example.com");

            String encabezado = navegador.findElement(By.cssSelector("h1")).getText();
            String esperado = "Example Domain";

            System.out.println("Encabezado: " + encabezado);
            if (esperado.equalsIgnoreCase(encabezado.trim())) {
                System.out.println("Resultado: coincide");
            } else {
                System.out.println("Resultado: no coincide");
            }
        } finally {
            navegador.quit();
        }
    }
}
