# Evaluación T2 - Pregunta 2: Pruebas Integrales de App Web con Selenium

**Alumno:** Verenzuela Daboin, Alexander Josue  
**Aplicación bajo prueba:** ACME Bank - Login (`login_acmebank.html`)

## Escenarios y pasos implementados
- **A) Configuración del WebDriver:** ChromeDriver, maximizar ventana, eliminar cookies, Implicit Wait de 10 segundos y navegación a `login_acmebank.html`.
- **Escenario 1 – Login exitoso:** `admin` / `12345` -> valida `"Bienvenido, admin"`.
- **Escenario 2 – Credenciales inválidas:** usuario y contraseña incorrectos -> valida `"Credenciales inválidas"`.
- **Escenario 3 – Campos vacíos:** clic sin ingresar datos -> valida `"Todos los campos son obligatorios"`.
- **C) Cerrar la sesión:** cierre del navegador con `driver.quit()`.

## Ejecución
```bash
mvn clean test
```
