import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

public class Ejercicio01 {

    static WebDriver driver;

    private static final Logger log =
            Logger.getLogger(Ejercicio01.class.getName());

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
                    "logs/Ejercicio01.log", true);

            fileHandler.setFormatter(new SimpleFormatter());
            log.addHandler(fileHandler);
            log.setUseParentHandlers(true);

            log.info("===== INICIO DE LA PRUEBA =====");

            driver = new ChromeDriver();

            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(15));

            driver.manage().window().maximize();
            log.info("Navegador maximizado");

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            log.info("Página de login OrangeHRM abierta");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.name("username")));

            log.info("Formulario de login cargado");

            capturar("01_login");
            log.info("Captura 01_login guardada");

            driver.findElement(By.name("username")).sendKeys("Admin");
            log.info("Usuario ingresado");

            driver.findElement(By.name("password")).sendKeys("claveincorrecta");
            log.info("Contraseña incorrecta ingresada");

            capturar("02_datos");
            log.info("Captura 02_datos guardada");

            driver.findElement(By.cssSelector("button[type='submit']")).click();
            log.info("Botón Login presionado");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".oxd-alert-content-text")));

            log.info("Mensaje de error visualizado correctamente");

            capturar("03_error");
            log.info("Captura 03_error guardada");

            System.out.println("Login incorrecto validado");
            log.info("Login incorrecto validado exitosamente");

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