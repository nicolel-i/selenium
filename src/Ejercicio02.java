import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio02 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio02.class.getName());

    public static void main(String[] args) {

        java.util.logging.FileHandler fileHandler = null;

        try {

            // Crear carpeta logs si no existe
            File carpetaLog = new File("logs");
            if (!carpetaLog.exists()) {
                carpetaLog.mkdirs();
            }

            // Configuración del archivo de log
            fileHandler = new java.util.logging.FileHandler(
                    "logs/Ejercicio02.log", true);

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
            log.info("Página Automation Exercise abierta");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.tagName("body")));

            capturar("01_home");
            log.info("Captura 01_home guardada");

            driver.findElement(By.linkText("Products")).click();
            log.info("Se hizo clic en Products");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("search_product")));

            capturar("02_products");
            log.info("Captura 02_products guardada");

            driver.findElement(By.id("search_product"))
                    .sendKeys("Top");
            log.info("Texto de búsqueda ingresado: Top");

            driver.findElement(By.id("submit_search"))
                    .click();
            log.info("Botón de búsqueda presionado");

            capturar("03_resultados");
            log.info("Captura 03_resultados guardada");

            System.out.println("Busqueda realizada");
            log.info("Búsqueda realizada correctamente");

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