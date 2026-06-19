import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio04 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio04.class.getName());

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
                    "logs/Ejercicio04.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://www.wikipedia.org");
            log.info("Página principal de Wikipedia abierta");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("search")));

            log.info("Campo de búsqueda encontrado");

            capturar("01_inicio");
            log.info("Captura 01_inicio guardada");

            driver.findElement(By.name("search"))
                    .sendKeys("Selenium");

            log.info("Texto de búsqueda ingresado: Selenium");

            capturar("02_busqueda");
            log.info("Captura 02_busqueda guardada");

            driver.findElement(By.name("search"))
                    .sendKeys(Keys.ENTER);

            log.info("Búsqueda ejecutada");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("firstHeading")));

            log.info("Artículo cargado correctamente");

            capturar("03_articulo");
            log.info("Captura 03_articulo guardada");

            System.out.println("Busqueda completada");
            log.info("Búsqueda completada exitosamente");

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