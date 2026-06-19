import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio17 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio17.class.getName());

    public static void main(String[] args) {

        java.util.logging.FileHandler fileHandler = null;

        try {

            // Configuración del archivo de log
            fileHandler = new java.util.logging.FileHandler(
                    "Log/Ejercicio17.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://www.demoblaze.com");
            log.info("Página Demoblaze abierta");

            capturar("01_home");
            log.info("Captura de la página principal realizada");

            driver.findElement(By.linkText("Phones")).click();
            log.info("Categoría Phones seleccionada");

            Thread.sleep(2000);

            capturar("02_phones");
            log.info("Captura de la categoría Phones realizada");

            log.info("Prueba ejecutada correctamente");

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

        String fecha =
                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);

        File destino = new File(
                "evidencias/" + nombre + "_" + fecha + ".png");

        FileHandler.copy(origen, destino);

        log.info("Captura almacenada en: " + destino.getAbsolutePath());
    }
}