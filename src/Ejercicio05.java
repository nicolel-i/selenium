import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio05 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio05.class.getName());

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
                    "logs/Ejercicio05.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://www.demoblaze.com");
            log.info("Página principal de Demoblaze abierta");

            capturar("01_home");
            log.info("Captura 01_home guardada");

            driver.findElement(By.linkText("Samsung galaxy s6")).click();
            log.info("Producto Samsung Galaxy S6 seleccionado");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("name")));

            capturar("02_producto1");
            log.info("Captura 02_producto1 guardada");

            driver.navigate().back();
            log.info("Regreso a la página principal");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("tbodyid")));

            driver.findElement(By.linkText("Nokia lumia 1520")).click();
            log.info("Producto Nokia Lumia 1520 seleccionado");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("name")));

            capturar("03_producto2");
            log.info("Captura 03_producto2 guardada");

            System.out.println("Dos productos consultados");
            log.info("Dos productos consultados correctamente");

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