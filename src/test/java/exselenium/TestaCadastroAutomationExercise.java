package exselenium;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestaCadastroAutomationExercise {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void abrirNavegador() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://automationexercise.com");
        assertEquals("Automation Exercise", driver.getTitle());
        assertTrue(driver.findElement(By.id("slider")).isDisplayed());
        driver.findElement(By.linkText("Signup / Login")).click();
        assertTrue(driver.findElement(By.xpath("//h2[normalize-space()='New User Signup!']")).isDisplayed());
    }

    @AfterEach
    public void fecharNavegador() {
        if (driver != null) driver.quit();
    }

    @Test
    public void cadastrarEExcluirConta() {
        cadastrarEExcluirConta("Teste Selenium");
    }

    // Valor limite: nome com um caractere, imediatamente acima do vazio.
    @Test
    public void cadastrarComNomeDeUmCaractere() {
        cadastrarEExcluirConta("A");
    }

    @Test
    public void cadastroComNomeVazio() {
        verificarCadastroInvalido("", "selenium@example.com", "signup-name");
    }

    @Test
    public void cadastroComEmailVazio() {
        verificarCadastroInvalido("Teste Selenium", "", "signup-email");
    }

    @Test
    public void cadastroComEmailSemArroba() {
        verificarCadastroInvalido("Teste Selenium", "emailinvalido", "signup-email");
    }

    private void verificarCadastroInvalido(String nome, String email, String campo) {
        driver.findElement(By.name("name")).sendKeys(nome);
        driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();
        assertEquals("https://automationexercise.com/login", driver.getCurrentUrl());
        assertFalse(driver.findElement(By.cssSelector("[data-qa='" + campo + "']"))
                .getDomProperty("validationMessage").isEmpty());
        assertTrue(driver.findElements(By.id("password")).isEmpty());
    }

    private void cadastrarEExcluirConta(String nome) {
        String email = "selenium-" + UUID.randomUUID() + "@example.com";
        driver.findElement(By.name("name")).sendKeys(nome);
        driver.findElement(By.xpath("//form[@action='/signup']//input[@type='email']")).sendKeys(email);
        driver.findElement(By.xpath("//form[@action='/signup']//button[@type='submit']")).click();

        WebElement titulo = wait.until(d -> d.findElement(By.cssSelector(".login-form h2")));
        assertTrue(titulo.isDisplayed());
        assertEquals("ENTER ACCOUNT INFORMATION", titulo.getText().toUpperCase(java.util.Locale.ROOT));
        driver.findElement(By.id("id_gender1")).click();
        assertEquals(nome, driver.findElement(By.id("name")).getAttribute("value"));
        assertEquals(email, driver.findElement(By.id("email")).getAttribute("value"));
        driver.findElement(By.id("password")).sendKeys("SenhaTeste123");
        new Select(driver.findElement(By.id("days"))).selectByValue("10");
        new Select(driver.findElement(By.id("months"))).selectByValue("5");
        new Select(driver.findElement(By.id("years"))).selectByValue("1995");
        driver.findElement(By.id("newsletter")).click();
        driver.findElement(By.id("optin")).click();

        driver.findElement(By.id("first_name")).sendKeys("Teste");
        driver.findElement(By.id("last_name")).sendKeys("Selenium");
        driver.findElement(By.id("company")).sendKeys("UFF");
        driver.findElement(By.id("address1")).sendKeys("Rua das Flores, 123");
        driver.findElement(By.id("address2")).sendKeys("Apto 1");
        new Select(driver.findElement(By.id("country"))).selectByVisibleText("India");
        driver.findElement(By.id("state")).sendKeys("RJ");
        driver.findElement(By.id("city")).sendKeys("Niteroi");
        driver.findElement(By.id("zipcode")).sendKeys("24000-000");
        driver.findElement(By.id("mobile_number")).sendKeys("21999999999");
        driver.findElement(By.xpath("//button[normalize-space()='Create Account']")).click();

        WebElement criado = wait.until(d -> d.findElement(By.cssSelector("[data-qa='account-created']")));
        assertTrue(criado.isDisplayed());
        assertEquals("ACCOUNT CREATED!", criado.getText().toUpperCase(java.util.Locale.ROOT));
        driver.findElement(By.linkText("Continue")).click();
        assertTrue(wait.until(d -> d.findElement(By.xpath("//a[contains(.,'Logged in as') and contains(.,'" + nome + "')]"))).isDisplayed());

        driver.findElement(By.linkText("Delete Account")).click();
        WebElement excluido = wait.until(d -> d.findElement(By.cssSelector("[data-qa='account-deleted']")));
        assertTrue(excluido.isDisplayed());
        assertEquals("ACCOUNT DELETED!", excluido.getText().toUpperCase(java.util.Locale.ROOT));
        driver.findElement(By.linkText("Continue")).click();
        assertTrue(wait.until(d -> d.findElement(By.id("slider"))).isDisplayed());
    }
}
