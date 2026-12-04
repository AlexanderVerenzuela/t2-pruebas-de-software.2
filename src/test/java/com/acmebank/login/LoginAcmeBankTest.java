package com.acmebank.login;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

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

    @Test
    @Order(2)
    @DisplayName("Escenario 1 - Login exitoso")
    void test1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensaje.getText());
        tomarCaptura("p2_escenario1_login_exitoso.png");
    }

    @Test
    @Order(3)
    @DisplayName("Escenario 2 - Credenciales invalidas")
    void test2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuario_incorrecto");
        driver.findElement(By.id("password")).sendKeys("clave_incorrecta");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Credenciales inválidas", mensaje.getText());
        tomarCaptura("p2_escenario2_credenciales_invalidas.png");
    }

    @Test
    @Order(4)
    @DisplayName("Escenario 3 - Campos vacios")
    void test3_camposVacios() {
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensaje = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensaje.getText());
        tomarCaptura("p2_escenario3_campos_vacios.png");
    }

    @Test
    @Order(5)
    @DisplayName("C) Cerrar la sesion usando driver.quit()")
    void test4_cerrarSesionConDriverQuit() {
        assertNotNull(((RemoteWebDriver) driver).getSessionId(), "La sesion debe estar activa antes de quit()");
        driver.quit();
        assertNull(((RemoteWebDriver) driver).getSessionId(), "La sesion debe quedar cerrada tras driver.quit()");
        System.out.println("ACME_LOG: Sesion cerrada correctamente con driver.quit()");
        driver = null;
    }

    @AfterEach
    void cerrarSesion() {
        if (driver != null) {
            driver.quit();
            System.out.println("ACME_LOG: Navegador cerrado con driver.quit() en @AfterEach");
        }
    }
}
