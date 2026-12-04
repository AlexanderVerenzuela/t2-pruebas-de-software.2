package com.acmebank.login;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class LoginAcmeBankTest {

    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {
        // Configurar WebDriver para Chrome
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");

        // Inicializar el driver
        driver = new ChromeDriver(options);

        // Maximizar ventana
        driver.manage().window().maximize();

        // Eliminar cookies
        driver.manage().deleteAllCookies();

        // Definir un Implicit Wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navegar a la pagina del ejercicio (login_acmebank.html)
        URL resource = getClass().getClassLoader().getResource("login_acmebank.html");
        assertNotNull(resource, "No se encontro el archivo login_acmebank.html");
        driver.get(resource.toExternalForm());
    }

    private void tomarCaptura(String nombreArchivo) {
        String dir = System.getProperty("screenshots.dir");
        if (dir == null || dir.isBlank()) {
            return;
        }
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destino = Path.of(dir, nombreArchivo);
            Files.createDirectories(destino.getParent());
            Files.copy(src.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("ACME_LOG: Captura guardada en " + destino);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar captura: " + nombreArchivo, e);
        }
    }

    @Test
    @Order(1)
    @DisplayName("A) Configuracion del WebDriver y navegacion a login_acmebank.html")
    void testA_configuracionWebDriverYNavegacion() {
        assertEquals("ACME Bank - Login", driver.getTitle());
        tomarCaptura("p2_A_configuracion_webdriver.png");
    }
}
