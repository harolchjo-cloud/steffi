import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio03Navegacion {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/");

            navegador.findElement(By.cssSelector("a[href='/inputs']")).click();

            String encabezado = navegador.findElement(By.tagName("h3")).getText();
            boolean llego = "Inputs".equals(encabezado);

            System.out.println("Pagina actual: " + navegador.getCurrentUrl());
            System.out.println(llego ? "Resultado: navegacion correcta" : "Resultado: navegacion incorrecta");
        } finally {
            navegador.quit();
        }
    }
}
