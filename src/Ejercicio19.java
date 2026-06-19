import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio19 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio19.class.getName());

    public static void main(String[] args) {

        java.util.logging.FileHandler fileHandler = null;

        try {

            // Configuración del archivo de log
            fileHandler = new java.util.logging.FileHandler(
                    "Log/Ejercicio19.log", true);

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
            log.info("Página Demoblaze abierta");

            driver.findElement(By.linkText("Samsung galaxy s6")).click();
            log.info("Producto Samsung Galaxy S6 seleccionado");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.linkText("Add to cart")));

            capturar("01_producto");
            log.info("Captura 01_producto guardada");

            driver.findElement(By.linkText("Add to cart")).click();
            log.info("Botón Add to cart presionado");

            Alert alerta = wait.until(
                    ExpectedConditions.alertIsPresent());

            String mensajeAlerta = alerta.getText();

            log.info("Alerta detectada: " + mensajeAlerta);
            System.out.println("Texto de la alerta: " + mensajeAlerta);

            capturar("02_alerta");
            log.info("Captura 02_alerta guardada");

            alerta.accept();
            log.info("Alerta aceptada");

            log.info("Validación de alerta completada correctamente");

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