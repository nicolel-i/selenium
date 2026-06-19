import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio12 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio12.class.getName());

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
                    "logs/Ejercicio12.log", true);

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
            log.info("Sitio Demoblaze abierto");

            driver.findElement(By.linkText("Samsung galaxy s6")).click();
            log.info("Producto Samsung Galaxy S6 seleccionado");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.className("name")));

            capturar("01_producto");
            log.info("Captura 01_producto guardada");

            driver.findElement(By.linkText("Add to cart")).click();
            log.info("Botón Add to cart presionado");

            wait.until(ExpectedConditions.alertIsPresent());

            Alert alerta = driver.switchTo().alert();
            log.info("Alerta encontrada: " + alerta.getText());

            alerta.accept();
            log.info("Alerta aceptada");

            capturar("02_agregado");
            log.info("Captura 02_agregado guardada");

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

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File("evidencias/" + nombre + ".png");

        FileHandler.copy(origen, destino);

        log.info("Captura almacenada en: " + destino.getAbsolutePath());
    }
}