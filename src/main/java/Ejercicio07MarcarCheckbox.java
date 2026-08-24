import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio07MarcarCheckbox {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://the-internet.herokuapp.com/checkboxes");

            WebElement primera = navegador.findElements(By.cssSelector("input[type='checkbox']")).get(0);

            if (!primera.isSelected()) {
                primera.click();
            }

            System.out.println(primera.isSelected()
                    ? "Resultado: primera casilla marcada"
                    : "Resultado: no fue posible marcarla");
        } finally {
            navegador.quit();
        }
    }
}
