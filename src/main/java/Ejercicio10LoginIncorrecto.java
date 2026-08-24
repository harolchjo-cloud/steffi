import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio10LoginIncorrecto {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://practicetestautomation.com/practice-test-login/");

            WebElement usuario = navegador.findElement(By.name("username"));
            WebElement clave = navegador.findElement(By.name("password"));

            usuario.sendKeys("usuarioPrueba");
            clave.sendKeys("claveIncorrecta");

            navegador.findElement(By.cssSelector("button#submit")).click();

            String error = navegador.findElement(By.id("error")).getText();
            boolean rechazo = error.toLowerCase().contains("invalid");

            System.out.println("Mensaje recibido: " + error);
            System.out.println(rechazo
                    ? "Resultado: el acceso fue rechazado correctamente"
                    : "Resultado: revisar validacion del acceso");
        } finally {
            navegador.quit();
        }
    }
}
