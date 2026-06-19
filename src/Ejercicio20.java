import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio20 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio20.class.getName());

    public static void main(String[] args) {

        java.util.logging.FileHandler fileHandler = null;

        try {

            // Configuración del archivo de log
            fileHandler = new java.util.logging.FileHandler(
                    "Log/Ejercicio20.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://automationexercise.com");
            log.info("Página principal de Automation Exercise abierta");

            capturar("01_home");
            log.info("Captura 01_home guardada");

            driver.findElement(By.linkText("Products")).click();
            log.info("Se hizo clic en Products");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("features_items")));

            log.info("Página de productos cargada correctamente");

            capturar("02_productos");
            log.info("Captura 02_productos guardada");

            driver.findElement(By.linkText("Contact us")).click();
            log.info("Se hizo clic en Contact Us");

            capturar("03_contacto");
            log.info("Captura 03_contacto guardada");

            log.info("Flujo completo ejecutado correctamente");

        } catch (Exception e) {

            log.severe("Error durante la ejecución: " + e.getMessage());
            e.printStackTrace();

        } finally {

            if (driver != null) {
                driver.quit();
                log.info("Navegador cerrado");
            }

            log.info("===== FIN DE LA PRUEBA =====");

            if (fileHandler != null) {
                fileHandler.close();
            }
        }
    }

    public static void capturar(String nombre) throws Exception {

        log.info("Tomando captura: " + nombre);

        File carpeta = new File("evidencias");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File("evidencias/" + nombre + ".png");

        FileHandler.copy(origen, destino);

        log.info("Captura almacenada en: " + destino.getAbsolutePath());
    }
}