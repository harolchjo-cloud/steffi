import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ejercicio01Titulo {
    public static void main(String[] args) {
        WebDriver navegador = new ChromeDriver();

        try {
            navegador.get("https://example.com");

            String tituloPagina = navegador.getTitle();
            boolean correcto = tituloPagina != null && tituloPagina.toLowerCase().contains("example");

            System.out.println("Titulo encontrado: " + tituloPagina);
            System.out.println(correcto
                    ? "Resultado: titulo correcto"
                    : "Resultado: titulo diferente al esperado");
        } finally {
            navegador.quit();
        }
    }
}
