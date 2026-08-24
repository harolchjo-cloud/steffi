import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio06CambiarDato {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/inputs");

            WebElement entrada = navegador.findElement(By.cssSelector("input[type='number']"));
            entrada.sendKeys("20");
            System.out.println("Primer valor: " + entrada.getAttribute("value"));

            entrada.clear();
            entrada.sendKeys("35");

            String resultado = entrada.getAttribute("value");
            System.out.println("Valor despues del cambio: " + resultado);
            System.out.println("Resultado: " + ("35".equals(resultado) ? "correcto" : "incorrecto"));
        } finally {
            navegador.quit();
        }
    }
}
