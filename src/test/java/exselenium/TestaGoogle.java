package exselenium;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestaGoogle {

    private WebDriver driver;
    private WebDriverWait wait;
    private String emailInexistente;

    @BeforeEach
    public void createDriver() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        emailInexistente = "selenium-" + UUID.randomUUID() + "@example.com";
        driver.get("https://automationexercise.com");
        assertEquals("Automation Exercise", driver.getTitle());
        assertTrue(driver.findElement(By.id("slider")).isDisplayed());
        driver.findElement(By.linkText("Signup / Login")).click();
        assertTrue(driver.findElement(By.xpath("//h2[normalize-space()='Login to your account']")).isDisplayed());
    }

    @AfterEach
    public void quitDriver() {
        if (driver != null) driver.quit();
    }

    // Classe de equivalência: formato válido, mas credenciais inexistentes (Test Case 3).
    @Test
    public void loginComEmailESenhaIncorretos() {
        preencherLogin(emailInexistente, "Teste");
        verificarErroLogin();
    }

    // Valor limite: senha com um caractere, imediatamente acima do vazio.
    @Test
    public void loginComSenhaDeUmCaractere() {
        preencherLogin(emailInexistente, "a");
        verificarErroLogin();
    }

    @Test
    public void loginComEmailVazio() {
        preencherLogin("", "Teste");
        verificarCampoInvalido("login-email");
    }

    @Test
    public void loginComSenhaVazia() {
        preencherLogin(emailInexistente, "");
        verificarCampoInvalido("login-password");
    }

    @Test
    public void loginComEmailSemArroba() {
        preencherLogin("emailinvalido", "Teste");
        verificarCampoInvalido("login-email");
    }

    private void preencherLogin(String endereco, String senha) {
        WebElement email = driver.findElement(By.cssSelector("[data-qa='login-email']"));
        WebElement password = driver.findElement(By.name("password"));
        email.sendKeys(endereco);
        password.sendKeys(senha);
        driver.findElement(By.cssSelector("[data-qa='login-button']")).click();
    }

    private void verificarErroLogin() {
        WebElement errorMessage = wait.until(d -> d.findElement(By.cssSelector(".login-form form p")));
        assertTrue(errorMessage.isDisplayed());
        assertEquals("Your email or password is incorrect!", errorMessage.getText());
    }

    private void verificarCampoInvalido(String campo) {
        assertEquals("https://automationexercise.com/login", driver.getCurrentUrl());
        assertFalse(driver.findElement(By.cssSelector("[data-qa='" + campo + "']"))
                .getDomProperty("validationMessage").isEmpty());
        assertTrue(driver.findElements(By.cssSelector(".login-form form p")).isEmpty());
    }
}
