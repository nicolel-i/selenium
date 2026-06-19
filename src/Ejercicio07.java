import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio07 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio07.class.getName());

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
                    "logs/Ejercicio07.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://www.demoblaze.com");
            log.info("Página principal de Demoblaze abierta");

            capturar("01_home");
            log.info("Captura 01_home guardada");

            driver.findElement(By.linkText("Contact")).click();
            log.info("Se hizo clic en Contact");

            Thread.sleep(2000);

            capturar("02_contact");
            log.info("Captura 02_contact guardada");

            // Cerrar modal Contact si está abierto
            try {
                driver.findElement(
                                By.cssSelector("#exampleModal .btn-secondary"))
                        .click();
                log.info("Modal Contact cerrado");
            } catch (Exception e) {
                log.warning("No fue posible cerrar el modal Contact");
            }

            driver.findElement(By.linkText("About us")).click();
            log.info("Se hizo clic en About us");

            Thread.sleep(2000);

            capturar("03_about");
            log.info("Captura 03_about guardada");

            // Cerrar modal About Us
            try {
                driver.findElement(
                                By.cssSelector("#videoModal .btn-secondary"))
                        .click();
                log.info("Modal About Us cerrado");
            } catch (Exception e) {
                log.warning("No fue posible cerrar el modal About Us");
            }

            driver.findElement(By.id("cartur")).click();
            log.info("Se accedió al carrito");

            Thread.sleep(2000);

            capturar("04_cart");
            log.info("Captura 04_cart guardada");

            log.info("Navegación completada correctamente");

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