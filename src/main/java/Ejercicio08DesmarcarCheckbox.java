import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio08DesmarcarCheckbox {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/checkboxes");

            WebElement segunda = navegador.findElements(By.cssSelector("input[type='checkbox']")).get(1);

            if (segunda.isSelected()) {
                segunda.click();
            }

            boolean libre = !segunda.isSelected();
            System.out.println(libre
                    ? "Resultado: segunda casilla desmarcada"
                    : "Resultado: la casilla continua marcada");
        } finally {
            navegador.quit();
        }
    }
}
