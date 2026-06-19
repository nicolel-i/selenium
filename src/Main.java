import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));


        File carpetaLogs = new File("Logs");
        if (!carpetaLogs.exists()) {
            carpetaLogs.mkdirs();
        }


        File carpetaEvidencias = new File("Evidencias");
        if (!carpetaEvidencias.exists()) {
            carpetaEvidencias.mkdirs();
        }

        FileWriter log = new FileWriter("Logs/ejecucionSegunda.log", true);

        try {

            log.write("\n====================================\n");
            log.write("Inicio de prueba: " + LocalDateTime.now() + "\n");

            driver.manage().window().maximize();

            driver.get("https://automationexercise.com/products");

            log.write("Página abierta correctamente\n");

            WebElement txtBusqueda = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("search_product")
                    )
            );

            txtBusqueda.sendKeys("Blue Top");

            log.write("Producto ingresado en búsqueda\n");

            WebElement btnBuscar = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("submit_search")
                    )
            );

            btnBuscar.click();

            log.write("Botón buscar presionado\n");

            WebElement tituloBusqueda = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//h2[contains(text(),'Searched Products')]")
                    )
            );

            if (tituloBusqueda.isDisplayed()) {

                log.write("Búsqueda realizada correctamente\n");

                System.out.println("Prueba exitosa");

            } else {

                log.write("Error en la búsqueda\n");

                System.out.println("Prueba fallida");
            }


            TakesScreenshot screenshot = (TakesScreenshot) driver;

            File origen = screenshot.getScreenshotAs(OutputType.FILE);

            File destino = new File("Evidencias/busqueda_producto.png");

            FileHandler.copy(origen, destino);

            log.write("Captura guardada correctamente\n");

            log.write("Fin de prueba: " + LocalDateTime.now() + "\n");
            log.write("====================================\n");


        } finally {

            log.close();
            driver.quit();
        }
    }
}