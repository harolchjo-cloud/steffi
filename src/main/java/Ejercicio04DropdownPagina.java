import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio04DropdownPagina {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/");

            navegador.findElement(By.cssSelector("a[href='/dropdown']")).click();

            String titulo = navegador.findElement(By.tagName("h3")).getText();
            System.out.println("Encabezado encontrado: " + titulo);

            if ("Dropdown List".equals(titulo)) {
                System.out.println("Resultado: se ingreso a la seccion correcta");
            } else {
                System.out.println("Resultado: la seccion no es la esperada");
            }
        } finally {
            navegador.quit();
        }
    }
}
