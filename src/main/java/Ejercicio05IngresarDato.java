import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio05IngresarDato {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/inputs");

            WebElement entrada = navegador.findElement(By.cssSelector("input[type='number']"));
            entrada.sendKeys("50");

            String recibido = entrada.getAttribute("value");
            System.out.println("Dato escrito: " + recibido);

            if ("50".equals(recibido)) {
                System.out.println("Resultado: dato ingresado correctamente");
            } else {
                System.out.println("Resultado: dato diferente");
            }
        } finally {
            navegador.quit();
        }
    }
}
