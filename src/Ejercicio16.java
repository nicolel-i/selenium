import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio16 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio16.class.getName());

    public static void main(String[] args) {

        java.util.logging.FileHandler fileHandler = null;

        try {

            // Configuración del archivo de log
            fileHandler = new java.util.logging.FileHandler(
                    "Log/Ejercicio16.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://www.wikipedia.org");
            log.info("Página principal de Wikipedia abierta");

            driver.findElement(By.name("search"))
                    .sendKeys("Java");

            log.info("Texto de búsqueda ingresado: Java");

            capturar("01_busqueda");
            log.info("Captura 01_busqueda guardada");

            driver.findElement(By.name("search"))
                    .sendKeys(Keys.ENTER);

            log.info("Búsqueda ejecutada");

            Thread.sleep(3000);

            capturar("02_articulo");
            log.info("Captura 02_articulo guardada");

            log.info("Artículo de Java cargado correctamente");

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